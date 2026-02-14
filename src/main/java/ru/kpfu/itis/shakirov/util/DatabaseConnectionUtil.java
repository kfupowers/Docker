package ru.kpfu.itis.shakirov.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandles;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.concurrent.TimeUnit;


public class DatabaseConnectionUtil {

    private static Connection connection;
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    public static Connection getConnection() {
        LOGGER.info("Getting connection");
        if (connection == null) {
            try {
                Class.forName("org.postgresql.Driver");
                connection = DriverManager.getConnection(
                        "jdbc:postgresql://db:5432/postgresd",
                        "postgres",
                        "teamwork.tf"
                );
                LOGGER.info("Database connection established");
            } catch (ClassNotFoundException | SQLException e) {
                LOGGER.error(e.getMessage());
                throw new RuntimeException(e);
            }
        }

        return connection;
    }
}
