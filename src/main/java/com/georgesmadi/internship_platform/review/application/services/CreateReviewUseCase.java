package com.georgesmadi.internship_platform.review.application.services;

import com.georgesmadi.internship_platform.review.application.commands.CreateReviewCommand;
import com.georgesmadi.internship_platform.review.domain.model.*;
import com.georgesmadi.internship_platform.review.domain.repositories.ReviewRepository;
import com.georgesmadi.internship_platform.review.domain.services.ReviewUniquenessPolicy;

public class CreateReviewUseCase {

    private final ReviewRepository reviewRepository;
    private final ReviewUniquenessPolicy uniquenessPolicy;

    public CreateReviewUseCase(ReviewRepository reviewRepository, ReviewUniquenessPolicy uniquenessPolicy) {
        this.reviewRepository = reviewRepository;
        this.uniquenessPolicy = uniquenessPolicy;
    }

    public ReviewId execute(CreateReviewCommand command) {

        uniquenessPolicy.ensureNoPreviousReview(command.getInternId(), command.getInternshipId());

        Review review = Review.create(
                command.getInternshipId(),
                command.getInternId(),
                command.getCompanyId(),
                command.getInformation()
        );

        return reviewRepository.save(review);
    }
}
