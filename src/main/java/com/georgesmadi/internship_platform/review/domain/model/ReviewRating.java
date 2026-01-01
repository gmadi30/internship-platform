package com.georgesmadi.internship_platform.review.domain.model;


import com.georgesmadi.internship_platform.review.domain.exceptions.ReviewInvalidRatingException;
import lombok.Getter;

@Getter
public class ReviewRating {

    private final int value;

    private ReviewRating(int value) {
        if (value < 0 || value > 5) {
            throw new ReviewInvalidRatingException("Rating value cannot be less than 0 or higher than 5");
        }
        this.value = value;
    }

    public static ReviewRating fromPrimitives(int value) {
        return new ReviewRating(value);
    }
}
