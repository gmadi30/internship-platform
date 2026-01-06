package com.georgesmadi.internship_platform.intern.infrastructure.controllers.dto;

public record CreateInternResponse(String id) {

    public static CreateInternResponse create(String id) {
        return new CreateInternResponse(id);
    }
}
