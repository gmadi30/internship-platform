package com.georgesmadi.internship_platform.intern.model.exceptions;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;

public class InternAlreadyVerifiedException extends DomainException {
    public InternAlreadyVerifiedException() {
        super("Intern already verified", 409);
    }
}
