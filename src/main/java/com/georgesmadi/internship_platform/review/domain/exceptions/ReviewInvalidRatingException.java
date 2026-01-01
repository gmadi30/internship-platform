package com.georgesmadi.internship_platform.review.domain.exceptions;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;

public class ReviewInvalidRatingException extends DomainException {
    public ReviewInvalidRatingException(String message) {
        super(message, 400);
    }
}
