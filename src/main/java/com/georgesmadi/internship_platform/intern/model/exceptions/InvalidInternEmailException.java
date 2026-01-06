package com.georgesmadi.internship_platform.intern.model.exceptions;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;

public class InvalidInternEmailException extends DomainException {
    public InvalidInternEmailException(String message) {
        super(message, 400);
    }
}
