package ru.kpfu.itis.shakirov.dao;

import ru.kpfu.itis.shakirov.dto.ReviewDto;
import ru.kpfu.itis.shakirov.entity.Review;

import java.util.List;

public interface ReviewDao {
    boolean save(Review review);
    List<ReviewDto> findByBookId(int bookId);
    boolean delete(int book_id, int account_id);
    boolean update(Review review);
}
