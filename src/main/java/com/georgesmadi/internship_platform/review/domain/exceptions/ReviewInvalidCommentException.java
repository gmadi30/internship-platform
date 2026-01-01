package com.georgesmadi.internship_platform.review.domain.exceptions;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;

public class ReviewInvalidCommentException extends DomainException {
    public ReviewInvalidCommentException(String message) {
        super(message, 400);
    }
}
