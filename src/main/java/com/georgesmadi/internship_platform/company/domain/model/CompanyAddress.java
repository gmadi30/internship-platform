package com.georgesmadi.internship_platform.company.domain.model;

import com.georgesmadi.internship_platform.company.domain.exceptions.InvalidCompanyAddressException;
import lombok.Getter;

import java.util.regex.Pattern;

@Getter
public class CompanyAddress {

    private static final Pattern TEXT_PATTERN =
            Pattern.compile("^[a-zA-Z0-9 .,'-]+$");

    private static final Pattern COUNTRY_PATTERN =
            Pattern.compile("^[a-zA-Z ]+$");

    private final String street;
    private final String city;
    private final String postalCode;
    private final String country;

    public CompanyAddress(String street, String city, String postalCode, String country) {
        this.street = normalizeAndValidate(
                street, "street", 3, 255, TEXT_PATTERN
        );

        this.city = normalizeAndValidate(
                city, "city", 2, 100, TEXT_PATTERN
        );

        this.postalCode = normalizeAndValidate(
                postalCode, "postalCode", 3, 20, null
        );

        this.country = normalizeAndValidate(
                country, "country", 2, 56, COUNTRY_PATTERN
        );
    }

    public static CompanyAddress create(String street, String city, String postalCode, String country) {
        return new CompanyAddress(street, city, postalCode, country);
    }

    public static CompanyAddress fromPrimitives(
            String street,
            String city,
            String postalCode,
            String country
    ) {
        return new CompanyAddress(street, city, postalCode, country);
    }

    private static String normalizeAndValidate(
            String value,
            String field,
            int min,
            int max,
            Pattern pattern
    ) {
        if (value == null) {
            throw new InvalidCompanyAddressException(field + " cannot be null");
        }

        String normalized = value.trim();

        if (normalized.isEmpty()) {
            throw new InvalidCompanyAddressException(field + " cannot be empty");
        }

        if (normalized.length() < min || normalized.length() > max) {
            throw new InvalidCompanyAddressException(
                    field + " length must be between " + min + " and " + max
            );
        }

        if (pattern != null && !pattern.matcher(normalized).matches()) {
            throw new InvalidCompanyAddressException(
                    field + " contains invalid characters"
            );
        }

        return normalized;
    }

}
