package com.georgesmadi.internship_platform.review.domain.model;

import com.georgesmadi.internship_platform.company.domain.model.CompanyId;
import com.georgesmadi.internship_platform.intern.model.InternId;
import com.georgesmadi.internship_platform.review.domain.enums.ReviewStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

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

    public static Review fromPrimitives(
            ReviewId id,
            InternshipId internshipId,
            InternId internId,
            CompanyId companyId,
            ReviewStatus status,
            ReviewInfo information
    ) {
        return new Review(
          id,
          internshipId,
          internId,
          companyId,
          status,
          information
        );
    }

    public UUID getId() {
        return this.id.getValue();
    }

    public UUID getInternId() {
        return this.internId.getValue();
    }

    public Optional<UUID> getInternshipId() {
        return internshipId != null
                ? internshipId.getValue()
                : Optional.empty();
    }

    public UUID getCompanyId() {
        return this.companyId.getValue();
    }

    public ReviewStatus getStatus() {
        return this.status;
    }

    public int getRating() {
        return this.info.getRating().getValue();
    }

    public String getComment() {
        return this.info.getComment().getValue();
    }

    public Instant getCreatedAt() {
        return this.info.getCreatedAt().getValue();
    }


}
