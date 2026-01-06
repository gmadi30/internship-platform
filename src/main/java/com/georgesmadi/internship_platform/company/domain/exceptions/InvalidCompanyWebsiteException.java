package com.georgesmadi.internship_platform.company.domain.exceptions;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;

public class InvalidCompanyWebsiteException extends DomainException {
    public InvalidCompanyWebsiteException(String message) {
        super(message, 400);
    }
}
