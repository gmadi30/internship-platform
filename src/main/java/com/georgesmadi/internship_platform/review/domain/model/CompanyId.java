package com.georgesmadi.internship_platform.review.domain.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class CompanyId {
    private final UUID value;

    public static CompanyId fromPrimitives(UUID value) {
        return new CompanyId(value);
    }
}
