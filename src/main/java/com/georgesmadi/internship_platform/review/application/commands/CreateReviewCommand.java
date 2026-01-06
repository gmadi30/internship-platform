package com.georgesmadi.internship_platform.review.application.commands;

import com.georgesmadi.internship_platform.intern.model.InternId;
import com.georgesmadi.internship_platform.review.domain.model.*;

import java.time.Instant;


public record CreateReviewCommand(
        InternshipId internshipId,
        InternId internId,
        CompanyId companyId,
        ReviewInfo information) {

    public static CreateReviewCommand create(
            String internshipId,
            String internId,
            String companyId,
            int rating,
            String comment
    ) {
        return new CreateReviewCommand(
                InternshipId.fromPrimitives(internshipId),
                InternId.fromPrimitives(internId),
                CompanyId.fromPrimitives(companyId),
                ReviewInfo.fromPrimitives(
                        rating,
                        comment,
                        Instant.now()
                )
        );
    }
}
