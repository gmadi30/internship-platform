package com.georgesmadi.internship_platform.intern.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;

import java.util.UUID;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class InternId {

    private final UUID id;

    public static InternId create() {
        return new InternId(UUID.randomUUID());
    }
    public static InternId fromPrimitives(UUID value) {
        return new InternId(value);
    }

    public UUID getValue() {
        return id;
    }
}
