package com.georgesmadi.internship_platform.company.domain.exceptions;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;

public class InvalidCompanyAddressException extends DomainException {
    public InvalidCompanyAddressException(String message) {
        super(message, 400);
    }
}
