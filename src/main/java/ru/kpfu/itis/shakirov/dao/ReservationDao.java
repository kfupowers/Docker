package ru.kpfu.itis.shakirov.dao;

import ru.kpfu.itis.shakirov.dto.DateDto;
import ru.kpfu.itis.shakirov.dto.UserBookReservationDto;
import ru.kpfu.itis.shakirov.entity.Reservation;
import ru.kpfu.itis.shakirov.entity.Review;

import java.util.Date;
import java.util.List;

public interface ReservationDao {
    boolean save(int bookId, int accountId);
    List<UserBookReservationDto> getAll();
    List<UserBookReservationDto> findByBookId(int bookId);
    List<UserBookReservationDto> findByUserId(int userId);
    Date extendReturn(int bookId, int accountId);
    DateDto receivedBook(int bookId, int accountId);
    Date returnedBook(int bookId, int accountId);
    boolean isReservationExists(int bookId, int accountId);
}
