package com.georgesmadi.internship_platform.company.domain.model;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum CompanyClaimStatus {

    UNCLAIMED("UNCLAIMED"),
    CLAIMED("CLAIMED");

    private final String value;

    CompanyClaimStatus(String value) {
        this.value = value;
    }

    public static CompanyClaimStatus from(String value) {
        return Arrays.stream(values())
                .filter(s -> s.value.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Unknown claim status: " + value
                ));
    }
}
