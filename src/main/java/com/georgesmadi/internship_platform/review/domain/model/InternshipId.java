package com.georgesmadi.internship_platform.review.domain.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class InternshipId {

    private final UUID value;

    public static InternshipId create() {
        return new InternshipId(UUID.randomUUID());
    }

    public static InternshipId fromPrimitives(String id) {
        return new InternshipId(UUID.fromString(id));
    }
}
