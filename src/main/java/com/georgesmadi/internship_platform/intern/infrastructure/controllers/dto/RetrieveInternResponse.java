package com.georgesmadi.internship_platform.intern.infrastructure.controllers.dto;

import com.georgesmadi.internship_platform.intern.model.Intern;

public record RetrieveInternResponse(
        String id,
        String name,
        String lastName,
        String email,
        boolean verified,
        String createdAt
) {
    public static RetrieveInternResponse create(Intern intern) {
        return new RetrieveInternResponse(
                intern.getId().toString(),
                intern.getName(),
                intern.getLastName(),
                intern.getEmail(),
                intern.isVerified(),
                intern.getCreatedAt().toString()
        );
    }
}
