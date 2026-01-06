package com.georgesmadi.internship_platform.company.domain.model;

import lombok.Getter;

@Getter
public class CompanyAddress {

    private final String street;
    private final String city;
    private final String postalCode;
    private final String country;

    public CompanyAddress(String street, String city, String postalCode, String country) {
        this.street = street;
        this.city = city;
        this.postalCode = postalCode;
        this.country = country;
    }

    public static CompanyAddress fromPrimitives(String street, String city, String postalCode, String country) {
        return new CompanyAddress(street, city, postalCode, country);
    }
}
