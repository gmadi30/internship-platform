package com.georgesmadi.internship_platform.intern.infrastructure.controllers.dto;

import com.georgesmadi.internship_platform.commons.domain.model.DomainPage;
import com.georgesmadi.internship_platform.intern.model.Intern;

import java.util.List;

public record RetrieveAllInternsResponse(
        List<InternItem> items,
        int page,
        int size,
        long totalItems
) {
    public static RetrieveAllInternsResponse create(DomainPage<Intern> interns) {

        return new RetrieveAllInternsResponse(
                interns.items().stream()
                        .map(InternItem::create)
                        .toList(),
                interns.page(),
                interns.size(),
                interns.totalItems()
                );
    }
}
