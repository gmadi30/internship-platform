package com.georgesmadi.internship_platform.commons.domain.model;

public class DomainException extends RuntimeException{

    private final int httpStatusCode;

    public DomainException(String message, int httpStatusCode) {
       super(message);
       this.httpStatusCode = httpStatusCode;
    }

    public int getHttpStatusCode() {
        return httpStatusCode;
    }
}
