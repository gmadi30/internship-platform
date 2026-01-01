package com.georgesmadi.internship_platform.review.domain.model;

import com.georgesmadi.internship_platform.review.domain.exceptions.ReviewInvalidCommentException;
import lombok.Getter;

@Getter
public class ReviewComment {

    private final String value;

    private ReviewComment(String value) {
        if (value == null) {
            throw new ReviewInvalidCommentException("Review comment cannot be null");
        }

        if (value.isBlank()) {
            throw new ReviewInvalidCommentException("Review comment cannot be empty");
        }
        this.value = value;
    }

    public static ReviewComment create(String value) {
        return new ReviewComment(value);
    }

    public static ReviewComment fromPrimitives(String value) {
        return new ReviewComment(value);
    }
}
