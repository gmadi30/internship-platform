package com.georgesmadi.internship_platform.company.domain.model;

import com.georgesmadi.internship_platform.company.domain.exceptions.InvalidCompanyNameException;

public record CompanyName(String value) {

    public CompanyName {
        if (value == null || value.isBlank()) {
            throw new InvalidCompanyNameException("Description cannot be null or empty");
        }

        if (value.length() < 2 || value.length() > 100) {
            throw new InvalidCompanyNameException("Length must be between 2 and 100 characters");
        }

    }

    public static CompanyName fromPrimitives(String value) {
        return new CompanyName(value);
    }
}
