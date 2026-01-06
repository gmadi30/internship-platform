package com.georgesmadi.internship_platform.review.infrastructure.repositories;

import com.georgesmadi.internship_platform.review.infrastructure.entity.ReviewEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataReviewRepository extends JpaRepository<ReviewEntity, UUID> {
    boolean existsByInternIdAndCompanyId(
            UUID internId,
            UUID companyId
    );
}
