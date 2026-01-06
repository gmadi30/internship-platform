package com.georgesmadi.internship_platform.intern.model.exceptions;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;

public class InternNotFoundException extends DomainException {
    public InternNotFoundException() {
        super("Intern not found", 404);
    }
}
