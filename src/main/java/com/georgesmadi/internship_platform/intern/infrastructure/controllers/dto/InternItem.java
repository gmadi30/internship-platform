package com.georgesmadi.internship_platform.intern.infrastructure.controllers.dto;

import com.georgesmadi.internship_platform.intern.model.Intern;

public record InternItem(
        String id,
        String name,
        String lastName,
        String email,
        boolean verified,
        String createdAt
) {
    public static InternItem create(Intern intern) {
        return new InternItem(
                intern.getId().toString(),
                intern.getName(),
                intern.getLastName(),
                intern.getLastName(),
                intern.isVerified(),
                intern.getCreatedAt().toString()
        );
    }
}
