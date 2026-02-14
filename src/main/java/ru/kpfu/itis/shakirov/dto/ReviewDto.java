package ru.kpfu.itis.shakirov.dto;

import ru.kpfu.itis.shakirov.dao.UserDao;
import ru.kpfu.itis.shakirov.entity.Review;

public class ReviewDto {
    private Review review;
    private UserDto userDto;
    public ReviewDto() {
    }

    public ReviewDto(Review review, UserDto userDto) {
        this.review = review;
        this.userDto = userDto;
    }

    public Review getReview() {
        return review;
    }

    public void setReview(Review review) {
        this.review = review;
    }

    public UserDto getUserDto() {
        return userDto;
    }

    public void setUserDao(UserDto userDto) {
        this.userDto = userDto;
    }
}
