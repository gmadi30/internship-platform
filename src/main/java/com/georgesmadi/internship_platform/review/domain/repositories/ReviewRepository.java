package com.georgesmadi.internship_platform.review.domain.repositories;

import com.georgesmadi.internship_platform.review.domain.model.InternId;
import com.georgesmadi.internship_platform.review.domain.model.InternshipId;
import com.georgesmadi.internship_platform.review.domain.model.Review;
import com.georgesmadi.internship_platform.review.domain.model.ReviewId;

public interface ReviewRepository {
    boolean existsByInternAndInternship(InternId internId, InternshipId internshipId);
    ReviewId save(Review review);
}
