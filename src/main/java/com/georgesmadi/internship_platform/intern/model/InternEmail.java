package com.georgesmadi.internship_platform.intern.model;

import com.georgesmadi.internship_platform.intern.model.exceptions.InvalidInternEmailException;
import lombok.Getter;

@Getter
public class InternEmail {

    public static final String EMAIL_REGEX = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,}$";
    private final String value;

    public InternEmail(String value) {
        if (value == null || value.isEmpty())
            throw new InvalidInternEmailException("Email cannot be null or empty");


        if (!isValidEmail(value)) {
            throw new InvalidInternEmailException("Email format is invalid");
        }

        this.value = value;
    }

    public static InternEmail fromPrimitives(String value) {
        return new InternEmail(value);
    }

    private boolean isValidEmail(String email) {
        // Simple regex for demonstration; replace with stricter one if desired
        return email.matches(EMAIL_REGEX);
    }
}
