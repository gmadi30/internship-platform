package com.georgesmadi.internship_platform.intern.model;

import java.util.Arrays;

public enum InternVerificationStatus {
    UNVERIFIED("UNVERIFIED"),
    VERIFIED("VERIFIED");

    private final String value;

    InternVerificationStatus(String value) {
        this.value = value;
    }

    public String value() { return value; }

    public static InternVerificationStatus from(String value) {
        return Arrays.stream(values())
                .filter(s -> s.value.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Unknown verification status: " + value
                ));
    }
}
