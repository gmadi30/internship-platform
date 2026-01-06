package com.georgesmadi.internship_platform.review.infrastructure.clients;

import com.georgesmadi.internship_platform.intern.model.InternId;
import com.georgesmadi.internship_platform.review.domain.enums.ReviewStatus;
import com.georgesmadi.internship_platform.review.domain.exceptions.ReviewNotFoundException;
import com.georgesmadi.internship_platform.review.domain.model.*;
import com.georgesmadi.internship_platform.review.domain.repositories.ReviewRepository;
import com.georgesmadi.internship_platform.review.infrastructure.entity.ReviewEntity;
import com.georgesmadi.internship_platform.review.infrastructure.repositories.SpringDataReviewRepository;
import org.springframework.stereotype.Repository;

@Repository
public class JpaReviewRepository implements ReviewRepository {

    private final SpringDataReviewRepository jpaRepository;

    public JpaReviewRepository(SpringDataReviewRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public boolean existsByInternIdAndCompanyId(InternId internId, CompanyId companyId) {
        return jpaRepository.existsByInternIdAndCompanyId(internId.getValue(), companyId.getValue());
    }

    @Override
    public ReviewId save(Review review) {
        ReviewEntity  reviewEntity = new ReviewEntity();
        reviewEntity.setInternshipId(review.getInternshipId().orElse(null));
        reviewEntity.setInternId(review.getInternId());
        reviewEntity.setCompanyId(review.getCompanyId());
        reviewEntity.setStatus(review.getStatus());
        reviewEntity.setRating(review.getRating());
        reviewEntity.setCreatedAt(review.getCreatedAt());
        reviewEntity.setId(review.getId());
        reviewEntity.setComment(review.getComment());

        ReviewEntity save = jpaRepository.save(reviewEntity);
        return ReviewId.fromPrimitives(save.getId().toString());
    }

    @Override
    public Review findById(ReviewId id) {
        return jpaRepository.findById(id.getValue()).map(
                entity -> Review.fromPrimitives(
                        ReviewId.fromPrimitives(entity.getId().toString()),
                        InternshipId.fromPrimitives(entity.getInternshipId().toString()),
                        InternId.fromPrimitives(entity.getInternId().toString()),
                        CompanyId.fromPrimitives(entity.getCompanyId().toString()),
                        ReviewStatus.from(entity.getStatus().value()),
                        ReviewInfo.fromPrimitives(
                                entity.getRating(),
                                entity.getComment(),
                                entity.getCreatedAt()
                        )
                )
        ).orElseThrow(ReviewNotFoundException::new);
    }
}
