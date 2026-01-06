package com.georgesmadi.internship_platform.review.domain.enums;

import java.util.Arrays;

public enum ReviewStatus {
    PENDING_MODERATION("PENDING"),
    APPROVED("APPROVED"),
    REJECTED("REJECTED");

    private final String value;

    ReviewStatus(String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    public static ReviewStatus from(String value) {
        return Arrays.stream(values())
                .filter(s -> s.value.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Unknown review status: " + value
                ));
    }
}
