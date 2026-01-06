package com.georgesmadi.internship_platform.company.domain.model;

import lombok.Getter;

@Getter
public class CompanyInfo {

    private final CompanyName name;
    private final CompanyDescription description;
    private final CompanyWebsite website;
    private final CompanyAddress address;

    public CompanyInfo(
            CompanyName name,
            CompanyDescription description,
            CompanyWebsite website,
            CompanyAddress address)
    {
        this.name = name;
        this.description = description;
        this.website = website;
        this.address = address;
    }

    public static CompanyInfo fromPrimitives(
            String name,
            String description,
            String website,
            String street,
            String city,
            String postalCode,
            String country) {
        return new CompanyInfo(
                CompanyName.fromPrimitives(name),
                CompanyDescription.fromPrimitives(description),
                CompanyWebsite.fromPrimitives(website),
                CompanyAddress.fromPrimitives(
                        street,
                        city,
                        postalCode,
                        country
                )

        );
    }
}
