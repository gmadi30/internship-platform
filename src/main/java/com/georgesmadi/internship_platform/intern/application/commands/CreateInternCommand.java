package com.georgesmadi.internship_platform.intern.application.commands;


public record CreateInternCommand(
        String name,
        String lastName,
        String email) {

    public static CreateInternCommand create(
            String name,
            String lastName,
            String email
    ) {
        return new CreateInternCommand(name, lastName, email);
    }
}
