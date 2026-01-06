package com.georgesmadi.internship_platform.review.domain.exceptions;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;

public class ReviewNotFoundException extends DomainException {
    public ReviewNotFoundException() {
        super("Review not found", 404);
    }
}
