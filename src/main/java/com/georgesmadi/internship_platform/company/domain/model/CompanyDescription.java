package com.georgesmadi.internship_platform.company.domain.model;

import com.georgesmadi.internship_platform.company.domain.exceptions.InvalidCompanyDescriptionException;
import lombok.Getter;

@Getter
public class CompanyDescription {

    private final String value;

    public CompanyDescription(String value) {
        if (value == null || value.isBlank()) {
            throw new InvalidCompanyDescriptionException("Description cannot be null or empty");
        }

        if (value.length() < 5 || value.length() > 255) {
            throw new InvalidCompanyDescriptionException("Length must be between 5 and 255 characters");
        }

        this.value = value;
    }

    public static CompanyDescription create(String value) {
        return new CompanyDescription(value);
    }

    public static CompanyDescription fromPrimitives(String value) {
        return new CompanyDescription(value);
    }
}
