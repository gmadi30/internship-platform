package com.georgesmadi.internship_platform.review.domain.model;


import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ReviewDate {

    private final Instant value;

    public static ReviewDate now() {
        return new ReviewDate(Instant.now());
    }

    public static ReviewDate fromPrimitives(Instant value) {
        return new ReviewDate(value);
    }
}
