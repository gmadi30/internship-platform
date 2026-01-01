package com.georgesmadi.internship_platform.commons.infrastructure;

import com.georgesmadi.internship_platform.commons.domain.model.DomainException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class GlobalExceptionHandler {

    @ExceptionHandler(DomainException.class)
    public ResponseEntity<String> handleReviewAlreadyExists(
            DomainException ex
    ) {
        return ResponseEntity
                .status(ex.getHttpStatusCode())
                .body(ex.getLocalizedMessage());
    }
}
