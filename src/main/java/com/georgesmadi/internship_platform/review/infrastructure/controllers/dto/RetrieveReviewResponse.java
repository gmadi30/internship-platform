package com.georgesmadi.internship_platform.review.infrastructure.controllers.dto;

import com.georgesmadi.internship_platform.review.domain.model.Review;

public record RetrieveReviewResponse(
        String id,
        String internId,
        String companyId,
        String internshipId,
        int rating,
        String comment,
        String status,
        String createdAt
) {

    public static RetrieveReviewResponse create(
            Review review
    ) {
        return new RetrieveReviewResponse(
                review.getId().toString(),
                review.getInternId().toString(),
                review.getCompanyId().toString(),
                review.getInternshipId().map(Object::toString).orElse(null),
                review.getRating(),
                review.getComment(),
                review.getStatus().value(),
                review.getCreatedAt().toString()
        );
    }
}
