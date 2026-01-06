package com.georgesmadi.internship_platform.review.infrastructure.entity;

import com.georgesmadi.internship_platform.review.domain.enums.ReviewStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(
        name = "reviews",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"intern_id", "company_id"}
        )
)
public class ReviewEntity {

    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(name = "internship_id", columnDefinition = "uuid")
    private UUID internshipId;

    @Column(name = "intern_id", nullable = false, columnDefinition = "uuid")
    private UUID internId;

    @Column(name = "company_id", nullable = false, columnDefinition = "uuid")
    private UUID companyId;

    @Column(name = "rating")
    private int rating;

    @Column(name = "comment")
    private String comment;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReviewStatus status;

    @Column(name = "created_at")
    private Instant createdAt;
}
