package com.georgesmadi.internship_platform.company.domain.model;

import lombok.Getter;

@Getter
public class CompanyName {

    private final String value;

    public CompanyName(String value) {
        this.value = value;
    }

    public static CompanyName fromPrimitives(String value) {
        return new CompanyName(value);
    }
}
