package com.georgesmadi.internship_platform.review.application.commands;

import com.georgesmadi.internship_platform.review.domain.model.*;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor(staticName = "create")
@Getter
public class CreateReviewCommand {
    private final ReviewId id;
    private final InternshipId internshipId;
    private final InternId internId;
    private final CompanyId companyId;
    private final ReviewInfo information;
}
