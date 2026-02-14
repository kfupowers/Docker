package ru.kpfu.itis.shakirov.dao;

import ru.kpfu.itis.shakirov.entity.Book;

import java.sql.SQLException;
import java.util.List;

public interface BookDao {

    List<Book> getAll(Integer role);

    List<Book> getWithSearch(Integer role, String search);

    Integer save(Book book) throws SQLException;

    Book getById(Integer id, Integer role);

    boolean delete(Integer id);

    boolean update(Book book);
}
