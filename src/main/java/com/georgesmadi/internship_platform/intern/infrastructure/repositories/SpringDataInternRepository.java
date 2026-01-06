package com.georgesmadi.internship_platform.intern.infrastructure.repositories;

import com.georgesmadi.internship_platform.intern.infrastructure.entity.InternEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataInternRepository extends JpaRepository<InternEntity, UUID> {

}
