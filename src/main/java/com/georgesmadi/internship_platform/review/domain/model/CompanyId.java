package com.georgesmadi.internship_platform.review.domain.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class CompanyId {

    private final UUID companyId;

    public static CompanyId create() {
        return new CompanyId(UUID.randomUUID());
    }

    public static CompanyId fromPrimitives(String id) {
        return new CompanyId(UUID.fromString(id));
    }
}
