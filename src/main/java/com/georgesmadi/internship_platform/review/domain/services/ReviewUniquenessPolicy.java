package com.georgesmadi.internship_platform.review.domain.services;

import com.georgesmadi.internship_platform.review.domain.exceptions.ReviewAlreadyExistsException;
import com.georgesmadi.internship_platform.review.domain.model.InternId;
import com.georgesmadi.internship_platform.review.domain.model.InternshipId;
import com.georgesmadi.internship_platform.review.domain.repositories.ReviewRepository;

public class ReviewUniquenessPolicy {

    private final ReviewRepository reviewRepository;


    public ReviewUniquenessPolicy(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public void ensureNoPreviousReview(InternId internId, InternshipId internshipId) {
        if (reviewRepository.existsByInternAndInternship(internId, internshipId)) {
            throw new ReviewAlreadyExistsException();
        }
    }
}
