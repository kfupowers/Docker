package ru.kpfu.itis.shakirov.dao.impl;

import ru.kpfu.itis.shakirov.dao.BookDao;
import ru.kpfu.itis.shakirov.entity.Book;
import ru.kpfu.itis.shakirov.entity.User;
import ru.kpfu.itis.shakirov.util.DatabaseConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDaoImpl implements BookDao {
    private final Connection connection = DatabaseConnectionUtil.getConnection();

    @Override
    public List<Book> getAll(Integer role) {
        String sql;
        if(role == 2 || role == 3) sql = "select * from library.books";
        else sql = "select * from library.books where published";

        try {
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(sql);
            List<Book> books = new ArrayList<>();
            if (rs != null) {
                while (rs.next()) {
                    books.add(
                            new Book(
                                    rs.getInt("id"),
                                    rs.getString("name"),
                                    rs.getString("author"),
                                    rs.getString("description"),
                                    rs.getString("photo_path"),
                                    rs.getInt("book_count"),
                                    rs.getBoolean("published")
                            )
                    );
                }
            }

            return books;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Book> getWithSearch(Integer role, String search) {
        String sql;
        if(role == 2 || role == 3) sql = "select * from library.books where name ilike ? or author ilike ?";
        else sql = "select * from library.books where published and (name ilike ? or author ilike ?)";

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, "%" + search.trim() + "%");
            statement.setString(2, "%" + search.trim() + "%");
            ResultSet rs = statement.executeQuery();
            List<Book> books = new ArrayList<>();
            if (rs != null) {
                while (rs.next()) {
                    books.add(
                            new Book(
                                    rs.getInt("id"),
                                    rs.getString("name"),
                                    rs.getString("author"),
                                    rs.getString("description"),
                                    rs.getString("photo_path"),
                                    rs.getInt("book_count"),
                                    rs.getBoolean("published")
                            )
                    );
                }
            }

            return books;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public Integer save(Book book) {
        String sql = "insert into library.books (name, author, description, photo_path, book_count, published) values (?, ?, ?, ?, ?, ?) RETURNING id";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, book.getName());
            preparedStatement.setString(2, book.getAuthor());
            preparedStatement.setString(3, book.getDescription());
            preparedStatement.setString(4, book.getPhotoPath());
            preparedStatement.setInt(5, book.getBookCount());
            preparedStatement.setBoolean(6, book.getPublished());
            preparedStatement.execute();
            ResultSet rs = preparedStatement.getResultSet();
            if(rs.next()) {
                return rs.getInt("id");
            }
            else return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Book getById(Integer id, Integer role) {
        String sql;
        if (role == 2 || role == 3) sql = "select * from library.books where id = ?";
        else sql = "select * from library.books where id = ? and published";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            ResultSet rs = preparedStatement.executeQuery();
            if(rs.next()) {
                return new Book(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("author"),
                        rs.getString("description"),
                        rs.getString("photo_path"),
                        rs.getInt("book_count"),
                        rs.getBoolean("published")
                );
            }
            else return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(Integer id) {
        String sql = "delete from library.books where id = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean update(Book book) {
        String sql = "UPDATE library.books SET name = ?, author = ?, description = ?, photo_path = ?, book_count = ?, published = ? WHERE id = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, book.getName());
            pstmt.setString(2, book.getAuthor());
            pstmt.setString(3, book.getDescription());
            pstmt.setString(4, book.getPhotoPath());
            pstmt.setInt(5, book.getBookCount());
            pstmt.setBoolean(6, book.getPublished());
            pstmt.setInt(7, book.getId());
            return pstmt.executeUpdate() > 0;
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
