package com.georgesmadi.internship_platform.company.domain.enums;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum CompanyStatus {

    ACTIVE("ACTIVE"),
    SUSPENDED("SUSPENDED"),
    DELETED("DELETED");

    private final String value;

    CompanyStatus(String value) {
        this.value = value;
    }

    public static CompanyStatus from(String value) {
        return Arrays.stream(values())
                .filter(s -> s.value.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Unknown claim status: " + value
                ));
    }
}
