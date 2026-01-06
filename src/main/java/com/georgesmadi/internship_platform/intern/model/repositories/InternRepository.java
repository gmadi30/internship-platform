package com.georgesmadi.internship_platform.intern.model.repositories;

import com.georgesmadi.internship_platform.commons.domain.model.DomainPage;
import com.georgesmadi.internship_platform.intern.model.Intern;
import com.georgesmadi.internship_platform.intern.model.InternId;

public interface InternRepository {
    InternId save(Intern intern);
    Intern findById(InternId id);
    DomainPage<Intern> findAll(int page, int size);
}
