package com.georgesmadi.internship_platform.review.infrastructure.controllers;

import com.georgesmadi.internship_platform.commons.domain.model.DomainPage;
import com.georgesmadi.internship_platform.review.application.commands.CreateReviewCommand;
import com.georgesmadi.internship_platform.review.application.services.CreateReviewUseCase;
import com.georgesmadi.internship_platform.review.application.services.RetrieveAllReviewsUseCase;
import com.georgesmadi.internship_platform.review.application.services.RetrieveReviewUseCase;
import com.georgesmadi.internship_platform.review.domain.model.*;
import com.georgesmadi.internship_platform.review.infrastructure.controllers.dto.CreateReviewRequest;
import com.georgesmadi.internship_platform.review.infrastructure.controllers.dto.CreateReviewResponse;
import com.georgesmadi.internship_platform.review.infrastructure.controllers.dto.RetrieveAllReviewsResponse;
import com.georgesmadi.internship_platform.review.infrastructure.controllers.dto.RetrieveReviewResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reviews")
@AllArgsConstructor
public class ReviewController {

    private final CreateReviewUseCase createReviewUseCase;
    private final RetrieveReviewUseCase retrieveReviewUseCase;
    private final RetrieveAllReviewsUseCase retrieveAllReviewsUseCase;

    @PostMapping
    public ResponseEntity<CreateReviewResponse> createReview(@RequestBody CreateReviewRequest request) {

        CreateReviewCommand command = CreateReviewCommand.create(
                request.internshipId,
                request.internId,
                request.companyId,
                request.rating,
                request.comment
        );

        ReviewId reviewId = createReviewUseCase.execute(command);
        CreateReviewResponse response = CreateReviewResponse.create(reviewId.getValue().toString());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{reviewId}")
    public ResponseEntity<RetrieveReviewResponse> retrieveReview(@PathVariable String reviewId) {
        Review review = retrieveReviewUseCase.execute(reviewId);
        RetrieveReviewResponse response = RetrieveReviewResponse.create(review);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    public ResponseEntity<RetrieveAllReviewsResponse> retrieveAllReviews(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        DomainPage<Review> reviews = retrieveAllReviewsUseCase.execute(page, size);
        RetrieveAllReviewsResponse response = RetrieveAllReviewsResponse.create(reviews);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
