package com.georgesmadi.internship_platform.review.domain.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ReviewId {

    private final UUID value;

    public static ReviewId create() {
        return new ReviewId(UUID.randomUUID());
    }

    public static ReviewId fromPrimitives(String value) {
        return  new ReviewId(UUID.fromString(value));
    }

}
