package ru.kpfu.itis.shakirov.entity;

import java.util.Date;

public class Reservation {

    private Integer bookId;
    private Integer accountId;
    private Date reservationDate;
    private Date receiveDate;
    private Date plannedReturnDate;
    private Date returnDate;

    public Reservation() {}

    public Reservation(Integer bookId, Integer accountId, Date reservationDate, Date receiveDate, Date plannedReturnDate, Date returnDate) {
        this.bookId = bookId;
        this.accountId = accountId;
        this.reservationDate = reservationDate;
        this.receiveDate = receiveDate;
        this.plannedReturnDate = plannedReturnDate;
        this.returnDate = returnDate;
    }



    public Integer getBookId() {
        return bookId;
    }

    public Integer getAccountId() {
        return accountId;
    }

    public Date getReservationDate() {
        return reservationDate;
    }

    public Date getReceiveDate() {
        return receiveDate;
    }

    public Date getPlannedReturnDate() {
        return plannedReturnDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }
}
