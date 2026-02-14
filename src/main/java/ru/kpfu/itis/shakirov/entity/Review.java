package ru.kpfu.itis.shakirov.entity;

public class Review {

    private Integer bookId;
    private Integer accountId;
    private Integer rating;
    private String description;

    public Review() {}

    public Review(Integer bookId, Integer accountId, Integer rating, String description) {
        this.bookId = bookId;
        this.accountId = accountId;
        this.rating = rating;
        this.description = description;
    }

    public Integer getBookId() {
        return bookId;
    }

    public Integer getAccountId() {
        return accountId;
    }

    public Integer getRating() {
        return rating;
    }

    public String getDescription() {
        return description;
    }
}