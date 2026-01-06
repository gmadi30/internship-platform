package com.georgesmadi.internship_platform.review.domain.model;

import java.util.Optional;
import java.util.UUID;

public class InternshipId {

    private final UUID value;

    public InternshipId(UUID value) {
        this.value = value;
    }

    public static InternshipId fromPrimitives(String value) {
        if (value == null || value.isEmpty()) return null;
        return new InternshipId(UUID.fromString(value));
    }

    public Optional<UUID> getValue() {
        return Optional.ofNullable(value);
    }

}
