package com.georgesmadi.internship_platform.company.domain.model;

import lombok.Getter;

@Getter
public class CompanyDescription {

    private final String value;

    public CompanyDescription(String value) {
        this.value = value;
    }

    public static CompanyDescription fromPrimitives(String value) {
        return new CompanyDescription(value);
    }
}
