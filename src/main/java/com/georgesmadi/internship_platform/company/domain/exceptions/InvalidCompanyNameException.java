package com.georgesmadi.internship_platform.company.domain.exceptions;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;

public class InvalidCompanyNameException extends DomainException {
    public InvalidCompanyNameException(String message) {
        super(message, 400);
    }
}
