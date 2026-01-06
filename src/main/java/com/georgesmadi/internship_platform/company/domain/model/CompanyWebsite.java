package com.georgesmadi.internship_platform.company.domain.model;

import lombok.Getter;

@Getter
public class CompanyWebsite {

    private final String value;

    public CompanyWebsite(String value) {
        this.value = value;
    }

    public static CompanyWebsite fromPrimitives(String value) {
        return new  CompanyWebsite(value);
    }
}
