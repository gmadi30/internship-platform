package com.georgesmadi.internship_platform.intern.application.services;

import com.georgesmadi.internship_platform.intern.application.commands.CreateInternCommand;
import com.georgesmadi.internship_platform.intern.model.Intern;
import com.georgesmadi.internship_platform.intern.model.InternEmail;
import com.georgesmadi.internship_platform.intern.model.InternId;
import com.georgesmadi.internship_platform.intern.model.InternName;
import com.georgesmadi.internship_platform.intern.model.repositories.InternRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CreateInternUseCase {

    private final InternRepository internRepository;

    public InternId execute(CreateInternCommand command) {
        Intern intern = Intern.create(
                InternName.fromPrimitives(
                        command.name(),
                        command.lastName()
                ),
                InternEmail.fromPrimitives(command.email())
        );
        return internRepository.save(intern);
    }


}
