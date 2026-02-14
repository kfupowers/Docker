package ru.kpfu.itis.shakirov.dto;

import java.util.Date;

public class DateDto {
    private Date receiveDate;
    private Date plannedReturnDate;
    public DateDto() {
    }

    public DateDto(Date receiveDate, Date plannedReturnDate) {
        this.receiveDate = receiveDate;
        this.plannedReturnDate = plannedReturnDate;
    }

    public Date getReceiveDate() {
        return receiveDate;
    }

    public void setReceiveDate(Date receiveDate) {
        this.receiveDate = receiveDate;
    }

    public Date getPlannedReturnDate() {
        return plannedReturnDate;
    }

    public void setPlannedReturnDate(Date plannedReturnDate) {
        this.plannedReturnDate = plannedReturnDate;
    }
}
