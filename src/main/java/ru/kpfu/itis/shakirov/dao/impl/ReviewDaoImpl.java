package ru.kpfu.itis.shakirov.dao.impl;

import ru.kpfu.itis.shakirov.dao.ReviewDao;
import ru.kpfu.itis.shakirov.dto.ReviewDto;
import ru.kpfu.itis.shakirov.dto.UserDto;
import ru.kpfu.itis.shakirov.entity.Review;
import ru.kpfu.itis.shakirov.entity.User;
import ru.kpfu.itis.shakirov.util.DatabaseConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReviewDaoImpl implements ReviewDao {

    private final Connection connection = DatabaseConnectionUtil.getConnection();

    @Override
    public boolean save(Review review) {

        String sql = "insert into library.reviews (book_id, account_id, rating, description) values (?, ?, ?, ?)";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, review.getBookId());
            preparedStatement.setInt(2, review.getAccountId());
            preparedStatement.setInt(3, review.getRating());
            preparedStatement.setString(4, review.getDescription());
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ReviewDto> findByBookId(int bookId) {
        String sql = "SELECT * FROM library.reviews JOIN library.accounts a on a.id = reviews.account_id WHERE book_id = ?";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, bookId);
            ResultSet resultSet = preparedStatement.executeQuery();
            List<ReviewDto> reviewDtos = new ArrayList<>();
            if (resultSet != null) {
                while (resultSet.next()) {
                    reviewDtos.add(
                            new ReviewDto(
                                new Review(
                                        resultSet.getInt("book_id"),
                                        resultSet.getInt("account_id"),
                                        resultSet.getInt("rating"),
                                        resultSet.getString("description")
                                ),
                                new UserDto(
                                        resultSet.getInt("id"),
                                        resultSet.getString("name"),
                                        resultSet.getString("login"),
                                        resultSet.getString("lastname"),
                                        resultSet.getString("photo_path"),
                                        resultSet.getInt("role")
                                )
                            )
                    );
                }
            }
            return reviewDtos;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(int bookId, int accountId) {
        String sql = "DELETE FROM library.reviews WHERE book_id = ? and account_id = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, bookId);
            pstmt.setInt(2, accountId);
            return pstmt.executeUpdate() > 0;
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean update(Review review) {
        String sql = "UPDATE library.reviews SET rating = ?, description = ? WHERE book_id = ? and account_id = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, review.getRating());
            pstmt.setString(2, review.getDescription());
            pstmt.setInt(3, review.getBookId());
            pstmt.setInt(4, review.getAccountId());
            return pstmt.executeUpdate() > 0;
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
