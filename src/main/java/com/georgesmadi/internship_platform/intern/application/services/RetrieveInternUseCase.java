package com.georgesmadi.internship_platform.intern.application.services;

import com.georgesmadi.internship_platform.intern.model.Intern;
import com.georgesmadi.internship_platform.intern.model.InternId;
import com.georgesmadi.internship_platform.intern.model.repositories.InternRepository;
import lombok.AllArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
public class RetrieveInternUseCase {

    private final InternRepository internRepository;

    public Intern execute(String internId) {
        return internRepository.findById(InternId.fromPrimitives(UUID.fromString(internId)));
    }
}
