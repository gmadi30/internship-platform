package com.georgesmadi.internship_platform.review.domain.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class InternId {

    private final UUID id;

    public static InternId fromPrimitives(String value) {
        return new InternId(UUID.fromString(value));
    }
}
