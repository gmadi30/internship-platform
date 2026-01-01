package com.georgesmadi.internship_platform.review.domain.model;

import com.georgesmadi.internship_platform.review.domain.enums.ReviewStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Review {
    private final ReviewId id;
    private final InternshipId internshipId;
    private final InternId internId;
    private final CompanyId companyId;
    private final ReviewStatus status;
    private final ReviewInfo info;

    public static Review create(
            InternshipId internshipId,
            InternId internId,
            CompanyId companyId,
            ReviewInfo information
    ) {
        return new Review(
                ReviewId.create(),
                internshipId,
                internId,
                companyId,
                ReviewStatus.PENDING_MODERATION,
                information
        );
    }
}
