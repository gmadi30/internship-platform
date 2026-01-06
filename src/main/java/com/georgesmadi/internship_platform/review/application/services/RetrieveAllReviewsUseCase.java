package com.georgesmadi.internship_platform.review.application.services;

import com.georgesmadi.internship_platform.commons.domain.model.DomainPage;
import com.georgesmadi.internship_platform.review.domain.model.Review;
import com.georgesmadi.internship_platform.review.domain.repositories.ReviewRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class RetrieveAllReviewsUseCase {

    private final ReviewRepository reviewRepository;

    public DomainPage<Review> execute(int page, int size) {
        return reviewRepository.findAll(page, size);
    }
}
