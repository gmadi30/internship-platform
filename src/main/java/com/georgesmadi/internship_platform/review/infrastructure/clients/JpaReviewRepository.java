package com.georgesmadi.internship_platform.review.infrastructure.clients;

import com.georgesmadi.internship_platform.commons.domain.model.DomainPage;
import com.georgesmadi.internship_platform.company.domain.model.CompanyId;
import com.georgesmadi.internship_platform.intern.model.InternId;
import com.georgesmadi.internship_platform.review.domain.enums.ReviewStatus;
import com.georgesmadi.internship_platform.review.domain.exceptions.ReviewNotFoundException;
import com.georgesmadi.internship_platform.review.domain.model.*;
import com.georgesmadi.internship_platform.review.domain.repositories.ReviewRepository;
import com.georgesmadi.internship_platform.review.infrastructure.entity.ReviewEntity;
import com.georgesmadi.internship_platform.review.infrastructure.repositories.SpringDataReviewRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.List;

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
        return ReviewId.fromPrimitives(save.getId());
    }

    @Override
    public Review findById(ReviewId id) {
        return jpaRepository.findById(id.getValue()).map(
                entity -> Review.fromPrimitives(
                        ReviewId.fromPrimitives(entity.getId()),
                        InternshipId.fromPrimitives(entity.getInternshipId()),
                        InternId.fromPrimitives(entity.getInternId()),
                        CompanyId.fromPrimitives(entity.getCompanyId()),
                        ReviewStatus.from(entity.getStatus().value()),
                        ReviewInfo.fromPrimitives(
                                entity.getRating(),
                                entity.getComment(),
                                entity.getCreatedAt()
                        )
                )
        ).orElseThrow(ReviewNotFoundException::new);
    }

    @Override
    public DomainPage<Review> findAll(int page, int size) {
        Page<ReviewEntity> pageResult = jpaRepository.findAll(PageRequest.of(page, size));

        List<Review> reviews = pageResult.getContent().stream()
                .map(entity -> Review.fromPrimitives(
                        ReviewId.fromPrimitives(entity.getId()),
                        InternshipId.fromPrimitives(entity.getInternshipId()),
                        InternId.fromPrimitives(entity.getInternId()),
                        CompanyId.fromPrimitives(entity.getCompanyId()),
                        entity.getStatus(),
                        ReviewInfo.fromPrimitives(
                                entity.getRating(),
                                entity.getComment(),
                                entity.getCreatedAt()
                        )
                ))
                .toList();

        return new DomainPage<>(
                reviews,
                pageResult.getNumber(),
                pageResult.getSize(),
                pageResult.getTotalElements()
        );
    }
}
