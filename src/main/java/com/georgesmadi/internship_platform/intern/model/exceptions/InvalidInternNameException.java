package com.georgesmadi.internship_platform.intern.model.exceptions;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;

public class InvalidInternNameException extends DomainException {
    public InvalidInternNameException() {
        super("First name and last name cannot be null or empty", 400);
    }
}
