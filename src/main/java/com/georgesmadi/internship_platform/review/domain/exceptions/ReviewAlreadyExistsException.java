package com.georgesmadi.internship_platform.review.domain.exceptions;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;

public class ReviewAlreadyExistsException extends DomainException {
    public ReviewAlreadyExistsException() {
        super("Review already exists", 409);
    }
}
