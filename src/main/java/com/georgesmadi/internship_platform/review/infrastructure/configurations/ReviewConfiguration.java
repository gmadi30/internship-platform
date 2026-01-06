package com.georgesmadi.internship_platform.review.infrastructure.configurations;

import com.georgesmadi.internship_platform.intern.application.services.RetrieveInternUseCase;
import com.georgesmadi.internship_platform.review.application.services.CreateReviewUseCase;
import com.georgesmadi.internship_platform.review.application.services.RetrieveAllReviewsUseCase;
import com.georgesmadi.internship_platform.review.application.services.RetrieveReviewUseCase;
import com.georgesmadi.internship_platform.review.domain.repositories.ReviewRepository;
import com.georgesmadi.internship_platform.review.domain.services.ReviewUniquenessPolicy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ReviewConfiguration {

    @Bean
    public CreateReviewUseCase createReviewUseCase(
            ReviewRepository reviewRepository,
            ReviewUniquenessPolicy uniquenessPolicy,
            RetrieveInternUseCase retrieveInternUseCase) {
        return new CreateReviewUseCase(reviewRepository, uniquenessPolicy, retrieveInternUseCase);
    }

    @Bean
    public ReviewUniquenessPolicy reviewUniquenessPolicy(ReviewRepository reviewRepository) {
        return new ReviewUniquenessPolicy(reviewRepository);
    }

    @Bean
    public RetrieveReviewUseCase retrieveReviewUseCase(ReviewRepository reviewRepository) {
        return new RetrieveReviewUseCase(reviewRepository);
    }

    @Bean
    public RetrieveAllReviewsUseCase retrieveAllReviewsUseCase(ReviewRepository reviewRepository) {
        return new RetrieveAllReviewsUseCase(reviewRepository);
    }
}
