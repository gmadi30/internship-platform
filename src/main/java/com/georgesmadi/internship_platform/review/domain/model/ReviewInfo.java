package com.georgesmadi.internship_platform.review.domain.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ReviewInfo {

    private final ReviewRating rating;
    private final ReviewComment comment;
    private final ReviewDate createdAt;

    public static ReviewInfo fromPrimitives(int rating, String comment, Instant createdAt) {
        return new ReviewInfo(
                ReviewRating.fromPrimitives(rating),
                ReviewComment.fromPrimitives(comment),
                ReviewDate.fromPrimitives(createdAt)
        );
    }
}
