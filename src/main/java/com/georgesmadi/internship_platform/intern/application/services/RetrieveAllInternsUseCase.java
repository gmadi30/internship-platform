package com.georgesmadi.internship_platform.intern.application.services;

import com.georgesmadi.internship_platform.commons.domain.model.DomainPage;
import com.georgesmadi.internship_platform.intern.model.Intern;
import com.georgesmadi.internship_platform.intern.model.repositories.InternRepository;


public class RetrieveAllInternsUseCase {

    private final InternRepository internRepository;

    public RetrieveAllInternsUseCase(InternRepository internRepository) {
        this.internRepository = internRepository;
    }

    public DomainPage<Intern> execute(int page, int size) {
        return internRepository.findAll(page, size);
    }
}
