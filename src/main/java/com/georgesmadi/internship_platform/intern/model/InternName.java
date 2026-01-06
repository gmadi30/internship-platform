package com.georgesmadi.internship_platform.intern.model;

import com.georgesmadi.internship_platform.intern.model.exceptions.InvalidInternNameException;
import lombok.Getter;

@Getter
public class InternName {

    private final String firstName;
    private final String lastName;

    public InternName(String firstName, String lastName) {
        if (firstName == null || firstName.isEmpty() || lastName == null || lastName.isEmpty()) {
            throw new InvalidInternNameException();
        }
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public static InternName fromPrimitives(String name, String lastName) {
        return new InternName(name, lastName);
    }
}
