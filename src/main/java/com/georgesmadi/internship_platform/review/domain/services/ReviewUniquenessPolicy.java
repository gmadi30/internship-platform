package com.georgesmadi.internship_platform.review.domain.services;

import com.georgesmadi.internship_platform.review.domain.exceptions.ReviewAlreadyExistsException;
import com.georgesmadi.internship_platform.intern.model.InternId;
import com.georgesmadi.internship_platform.company.domain.model.CompanyId;
import com.georgesmadi.internship_platform.review.domain.repositories.ReviewRepository;

public class ReviewUniquenessPolicy {

    private final ReviewRepository reviewRepository;

    public ReviewUniquenessPolicy(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public void ensureNoPreviousReview(InternId internId, CompanyId companyId) {
        if (reviewRepository.existsByInternIdAndCompanyId(internId, companyId)) {
            throw new ReviewAlreadyExistsException();
        }
    }
}
