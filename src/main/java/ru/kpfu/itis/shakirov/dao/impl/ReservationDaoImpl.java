package ru.kpfu.itis.shakirov.dao.impl;

import ru.kpfu.itis.shakirov.dao.ReservationDao;
import ru.kpfu.itis.shakirov.dto.DateDto;
import ru.kpfu.itis.shakirov.dto.UserBookReservationDto;
import ru.kpfu.itis.shakirov.dto.UserDto;
import ru.kpfu.itis.shakirov.entity.Book;
import ru.kpfu.itis.shakirov.entity.Reservation;
import ru.kpfu.itis.shakirov.entity.Review;
import ru.kpfu.itis.shakirov.entity.User;
import ru.kpfu.itis.shakirov.util.DatabaseConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationDaoImpl implements ReservationDao {
    private final Connection connection = DatabaseConnectionUtil.getConnection();

    @Override
    public boolean save(int bookId, int accountId) {

        String sql = "insert into library.reservations (book_id, account_id) values (?, ?)";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, bookId);
            preparedStatement.setInt(2, accountId);
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<UserBookReservationDto> getAll() {
        String sql;
        sql = """
        select *, a.photo_path as app, b.photo_path as bpp, a.name as an, b.name as bn, a.id as aid, b.id as bid from library.reservations 
        JOIN library.accounts a on a.id = reservations.account_id
        Join library.books b on b.id = reservations.book_id
         ORDER BY return_date DESC NULLS FIRST, reservation_date DESC 
        """;

        try {
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(sql);
            List<UserBookReservationDto> reservations = new ArrayList<>();
            if (rs != null) {
                while (rs.next()) {
                    reservations.add(
                            new UserBookReservationDto(
                                    new UserDto(
                                            rs.getInt("aid"),
                                            rs.getString("an"),
                                            rs.getString("login"),
                                            rs.getString("lastname"),
                                            rs.getString("app"),
                                            rs.getInt("role")
                                    ),
                                    new Book(
                                            rs.getInt("bid"),
                                            rs.getString("bn"),
                                            rs.getString("author"),
                                            rs.getString("description"),
                                            rs.getString("bpp"),
                                            rs.getInt("book_count"),
                                            rs.getBoolean("published")
                                    ),
                                    new Reservation(
                                            rs.getInt("book_id"),
                                            rs.getInt("account_id"),
                                            rs.getDate("reservation_date"),
                                            rs.getDate("receive_date"),
                                            rs.getDate("planned_return_date"),
                                            rs.getDate("return_date")
                                    )
                            ));
                }
            }

            return reservations;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<UserBookReservationDto> findByBookId(int bookId) {
        String sql = """
                        select *, a.photo_path as app, b.photo_path as bpp, a.name as an, b.name as bn, a.id as aid, b.id as bid from library.reservations 
        JOIN library.accounts a on a.id = reservations.account_id
                        Join library.books b on b.id = reservations.book_id
                        WHERE book_id = ?
                        ORDER BY return_date DESC NULLS FIRST, reservation_date DESC 
        """;

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, bookId);
            ResultSet rs = preparedStatement.executeQuery();
            List<UserBookReservationDto> reservations = new ArrayList<>();
            if (rs != null) {
                while (rs.next()) {
                    reservations.add(
                            new UserBookReservationDto(
                                    new UserDto(
                                            rs.getInt("aid"),
                                            rs.getString("an"),
                                            rs.getString("login"),
                                            rs.getString("lastname"),
                                            rs.getString("app"),
                                            rs.getInt("role")
                                    ),
                                    new Book(
                                            rs.getInt("bid"),
                                            rs.getString("bn"),
                                            rs.getString("author"),
                                            rs.getString("description"),
                                            rs.getString("bpp"),
                                            rs.getInt("book_count"),
                                            rs.getBoolean("published")
                                    ),
                                    new Reservation(
                                            rs.getInt("book_id"),
                                            rs.getInt("account_id"),
                                            rs.getDate("reservation_date"),
                                            rs.getDate("receive_date"),
                                            rs.getDate("planned_return_date"),
                                            rs.getDate("return_date")
                                    )
                            ));
                }
            }

            return reservations;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<UserBookReservationDto> findByUserId(int userId) {
        String sql = """
                        select *, a.photo_path as app, b.photo_path as bpp, a.name as an, b.name as bn, a.id as aid, b.id as bid from library.reservations 
        JOIN library.accounts a on a.id = reservations.account_id
                        Join library.books b on b.id = reservations.book_id
                        WHERE account_id = ?
                        ORDER BY return_date DESC NULLS FIRST, reservation_date DESC 
        """;

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, userId);
            ResultSet rs = preparedStatement.executeQuery();
            List<UserBookReservationDto> reservations = new ArrayList<>();
            if (rs != null) {
                while (rs.next()) {
                    reservations.add(
                            new UserBookReservationDto(
                                    new UserDto(
                                            rs.getInt("aid"),
                                            rs.getString("an"),
                                            rs.getString("login"),
                                            rs.getString("lastname"),
                                            rs.getString("app"),
                                            rs.getInt("role")
                                    ),
                                    new Book(
                                            rs.getInt("bid"),
                                            rs.getString("bn"),
                                            rs.getString("author"),
                                            rs.getString("description"),
                                            rs.getString("bpp"),
                                            rs.getInt("book_count"),
                                            rs.getBoolean("published")
                                    ),
                                    new Reservation(
                                            rs.getInt("book_id"),
                                            rs.getInt("account_id"),
                                            rs.getDate("reservation_date"),
                                            rs.getDate("receive_date"),
                                            rs.getDate("planned_return_date"),
                                            rs.getDate("return_date")
                                    )
                    ));
                }
            }

            return reservations;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Date extendReturn(int bookId, int accountId) {
        String sql = "UPDATE library.reservations SET planned_return_date = current_date +  INTERVAL '14 days' WHERE book_id = ? and account_id = ? and return_date is NULL RETURNING planned_return_date";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, bookId);
            pstmt.setInt(2, accountId);
            ResultSet rs = pstmt.executeQuery();
            if(rs.next())  return rs.getDate("planned_return_date");
            else return null;
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public DateDto receivedBook(int bookId, int accountId) {
        String sql = "UPDATE library.reservations SET receive_date = current_date, planned_return_date = current_date +  INTERVAL '14 days' WHERE book_id = ? and account_id = ? and receive_date is NULL RETURNING receive_date, planned_return_date";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, bookId);
            pstmt.setInt(2, accountId);
            ResultSet rs = pstmt.executeQuery();
            if(rs.next()) {
                return new DateDto(rs.getDate("receive_date"), rs.getDate("planned_return_date"));
            }
            else return null;
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Date returnedBook(int bookId, int accountId) {
        String sql = "UPDATE library.reservations SET return_date = current_date WHERE book_id = ? and account_id = ? and return_date is NULL RETURNING return_date";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, bookId);
            pstmt.setInt(2, accountId);
            ResultSet rs = pstmt.executeQuery();
            if(rs.next())  return pstmt.getResultSet().getDate("return_date");
            else return null;
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean isReservationExists(int bookId, int accountId) {
        String sql = "SELECT 1  From library.reservations WHERE book_id = ? and account_id = ? and return_date is NULL";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, bookId);
            pstmt.setInt(2, accountId);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
