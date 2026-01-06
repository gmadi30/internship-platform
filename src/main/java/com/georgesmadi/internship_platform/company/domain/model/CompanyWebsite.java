package com.georgesmadi.internship_platform.company.domain.model;

import com.georgesmadi.internship_platform.company.domain.exceptions.InvalidCompanyWebsiteException;
import lombok.Getter;

@Getter
public class CompanyWebsite {

    private final String value;

    private static final String URL_PATTERN = "^(https?://)?([\\w.-]+)\\.([a-zA-Z]{2,})([/\\w .,-]*)*/?$";

    public CompanyWebsite(String value) {
        if (value == null || value.isBlank()) {
            throw new InvalidCompanyWebsiteException("Description cannot be null or empty");
        }

        if (value.length() < 8 || value.length() > 2083) {
            throw new InvalidCompanyWebsiteException("Length must be between 8 and 50 characters");
        }

        if (!isWebsiteValid(value)) {
            throw new InvalidCompanyWebsiteException("Invalid website url");
        }

        this.value = value;
    }

    public static CompanyWebsite fromPrimitives(String value) {
        return new  CompanyWebsite(value);
    }

    private boolean isWebsiteValid(String website) {
        return website.matches(URL_PATTERN);
    }
}
