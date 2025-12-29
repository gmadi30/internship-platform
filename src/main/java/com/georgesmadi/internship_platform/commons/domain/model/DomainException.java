package com.georgesmadi.internship_platform.commons.domain.model;

public class DomainException extends RuntimeException{
    public DomainException(String message, int httpStatus) {
        return super(message, httpStatus);
    }
}
