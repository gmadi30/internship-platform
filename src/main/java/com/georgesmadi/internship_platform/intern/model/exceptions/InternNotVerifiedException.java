package com.georgesmadi.internship_platform.intern.model.exceptions;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;

public class InternNotVerifiedException extends DomainException {
    public InternNotVerifiedException() {
        super("Intern not verified", 409);
    }
}
