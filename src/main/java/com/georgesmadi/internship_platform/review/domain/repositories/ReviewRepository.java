package com.georgesmadi.internship_platform.review.domain.repositories;

import com.georgesmadi.internship_platform.commons.domain.model.DomainPage;
import com.georgesmadi.internship_platform.intern.model.InternId;
import com.georgesmadi.internship_platform.company.domain.model.CompanyId;
import com.georgesmadi.internship_platform.review.domain.model.Review;
import com.georgesmadi.internship_platform.review.domain.model.ReviewId;

public interface ReviewRepository {
    boolean existsByInternIdAndCompanyId(InternId internId, CompanyId companyId);
    ReviewId save(Review review);
    Review findById(ReviewId id);
    DomainPage<Review> findAll(int page, int size);
}
