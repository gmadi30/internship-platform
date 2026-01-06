package com.georgesmadi.internship_platform.review.application.services;

import com.georgesmadi.internship_platform.review.domain.model.Review;
import com.georgesmadi.internship_platform.review.domain.model.ReviewId;
import com.georgesmadi.internship_platform.review.domain.repositories.ReviewRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class RetrieveReviewUseCase {

    private final ReviewRepository reviewRepository;

    public Review execute(String reviewId) {
        return reviewRepository.findById(ReviewId.fromPrimitives(reviewId));
    }
}
