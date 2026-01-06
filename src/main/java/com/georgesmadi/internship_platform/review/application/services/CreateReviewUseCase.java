package com.georgesmadi.internship_platform.review.application.services;

import com.georgesmadi.internship_platform.intern.application.services.RetrieveInternUseCase;
import com.georgesmadi.internship_platform.intern.model.Intern;
import com.georgesmadi.internship_platform.intern.model.exceptions.InternNotVerifiedException;
import com.georgesmadi.internship_platform.review.application.commands.CreateReviewCommand;
import com.georgesmadi.internship_platform.review.domain.model.*;
import com.georgesmadi.internship_platform.review.domain.repositories.ReviewRepository;
import com.georgesmadi.internship_platform.review.domain.services.ReviewUniquenessPolicy;


public class CreateReviewUseCase {

    private final ReviewRepository reviewRepository;
    private final ReviewUniquenessPolicy uniquenessPolicy;
    private final RetrieveInternUseCase retrieveIntern;


    public CreateReviewUseCase(ReviewRepository reviewRepository, ReviewUniquenessPolicy uniquenessPolicy, RetrieveInternUseCase retrieveIntern) {
        this.reviewRepository = reviewRepository;
        this.uniquenessPolicy = uniquenessPolicy;
        this.retrieveIntern = retrieveIntern;
    }

    public ReviewId execute(CreateReviewCommand command) {

        Intern intern = retrieveIntern.execute(command.internId().getValue().toString());

        if (!intern.isVerified()) {
            throw new InternNotVerifiedException();
        }

        uniquenessPolicy.ensureNoPreviousReview(command.internId(), command.companyId());

        Review review = Review.create(
                command.internshipId(),
                command.internId(),
                command.companyId(),
                command.information()
        );

        return reviewRepository.save(review);
    }
}
