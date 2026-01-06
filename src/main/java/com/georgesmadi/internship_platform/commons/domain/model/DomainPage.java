package com.georgesmadi.internship_platform.commons.domain.model;

import java.util.List;

public record DomainPage<T>(
        List<T> items,
        int page,
        int size,
        long totalItems
) {
}
