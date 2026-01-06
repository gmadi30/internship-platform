package com.georgesmadi.internship_platform.review.infrastructure.controllers.dto;

public record CreateReviewResponse(String id) {

    public static CreateReviewResponse create(String id) {
        return new CreateReviewResponse(id);
    }
}
