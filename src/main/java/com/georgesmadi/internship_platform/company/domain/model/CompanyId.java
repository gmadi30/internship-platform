package com.georgesmadi.internship_platform.company.domain.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class CompanyId {

    private final UUID value;

    public static CompanyId create() {
        return new CompanyId(UUID.randomUUID());
    }

    public static CompanyId fromPrimitives(UUID value) {
        return new CompanyId(value);
    }
}
