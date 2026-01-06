package com.georgesmadi.internship_platform.company.domain.exceptions;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;

public class InvalidCompanyDescriptionException extends DomainException {
    public InvalidCompanyDescriptionException(String message) {
        super(message, 400);
    }
}
