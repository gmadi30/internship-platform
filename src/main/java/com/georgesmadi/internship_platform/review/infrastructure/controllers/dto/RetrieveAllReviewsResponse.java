package com.georgesmadi.internship_platform.review.infrastructure.controllers.dto;


import com.georgesmadi.internship_platform.commons.domain.model.DomainPage;
import com.georgesmadi.internship_platform.review.domain.model.Review;

import java.util.List;

public record RetrieveAllReviewsResponse(
        List<ReviewItem> items,
        int page,
        int size,
        long totalItems
) {
    public static RetrieveAllReviewsResponse create(DomainPage<Review> reviews) {
        return new RetrieveAllReviewsResponse(
                reviews.items().stream()
                        .map(ReviewItem::create)
                        .toList(),
                reviews.page(),
                reviews.size(),
                reviews.totalItems()
        );
    }
}
