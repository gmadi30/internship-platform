package com.georgesmadi.internship_platform.commons.infrastructure;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;
import com.georgesmadi.internship_platform.commons.domain.model.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DomainException.class)
    public ResponseEntity<ErrorResponse> exceptionHandler(
            DomainException ex
    ) {
        return ResponseEntity
                .status(ex.getHttpStatusCode())
                .body(new ErrorResponse(ex.getMessage()));
    }
}
