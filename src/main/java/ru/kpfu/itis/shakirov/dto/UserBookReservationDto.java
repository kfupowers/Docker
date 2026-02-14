package ru.kpfu.itis.shakirov.dto;

import ru.kpfu.itis.shakirov.entity.Book;
import ru.kpfu.itis.shakirov.entity.Reservation;
import ru.kpfu.itis.shakirov.entity.User;

public class UserBookReservationDto {
    private UserDto user;
    private Book book;
    private Reservation reservation;

    public UserBookReservationDto() {
    }

    public UserBookReservationDto(UserDto user, Book book, Reservation reservation) {
        this.user = user;
        this.book = book;
        this.reservation = reservation;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }
}
