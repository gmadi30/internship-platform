package com.georgesmadi.internship_platform.review.domain.model;

import com.georgesmadi.internship_platform.review.domain.enums.ReviewStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;

import java.time.Instant;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Review {
    private final ReviewId id;
    private final InternshipId internshipId;
    private final InternId internId;
    private final CompanyId companyId;
    private final Rating rating;
    private final Comment comment;
    private final ReviewStatus status;
    private final ReviewDate createdAt;

    public static Review create(
            InternshipId internshipId,
            InternId internId,
            CompanyId companyId,
            Rating rating,
            Comment comment
    ) {
        return new Review(
                ReviewId.create(),
                internshipId,
                internId,
                companyId,
                rating,
                comment,
                ReviewStatus.PENDING_MODERATION,
                ReviewDate.now()
        );
    }

    public static Review fromPrimitives(
            String id,
            String internshipId,
            String internId,
            String companyId,
            int rating,
            String comment,
            ReviewStatus status,
            String createdAt
    ) {
        return new Review(
                ReviewId.fromPrimitives(id),
                InternshipId.fromPrimitives(internshipId),
                InternId.fromPrimitives(internId),
                CompanyId.fromPrimitives(companyId),
                Rating.fromPrimitives(rating),
                Comment.fromPrimitives(comment),
                status,
                ReviewDate.fromPrimitives(createdAt)
        );
    }

}
