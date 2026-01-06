package com.georgesmadi.internship_platform.intern.infrastructure.clients;

import com.georgesmadi.internship_platform.commons.domain.model.DomainPage;
import com.georgesmadi.internship_platform.intern.infrastructure.entity.InternEntity;
import com.georgesmadi.internship_platform.intern.infrastructure.repositories.SpringDataInternRepository;
import com.georgesmadi.internship_platform.intern.model.Intern;
import com.georgesmadi.internship_platform.intern.model.InternEmail;
import com.georgesmadi.internship_platform.intern.model.InternId;
import com.georgesmadi.internship_platform.intern.model.InternName;
import com.georgesmadi.internship_platform.intern.model.exceptions.InternNotFoundException;
import com.georgesmadi.internship_platform.intern.model.repositories.InternRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class JpaInternRepository implements InternRepository {

    private final SpringDataInternRepository internRepository;

    public JpaInternRepository(SpringDataInternRepository internRepository) {
        this.internRepository = internRepository;
    }

    @Override
    public InternId save(Intern intern) {

        InternEntity  internEntity = new InternEntity();
        internEntity.setId(intern.getId());
        internEntity.setName(intern.getName());
        internEntity.setLastName(intern.getLastName());
        internEntity.setEmail(intern.getEmail());
        internEntity.setVerificationStatus(intern.getVerificationStatus());
        internEntity.setCreatedAt(intern.getCreatedAt());

        InternEntity save = internRepository.save(internEntity);

        return InternId.fromPrimitives(save.getId().toString());
    }

    @Override
    public Intern findById(InternId id) {
        return internRepository.findById(id.getValue())
                .map(entity -> Intern.fromPrimitives(
                        InternId.fromPrimitives(entity.getId().toString()),
                        InternName.fromPrimitives(entity.getName(), entity.getLastName()),
                        InternEmail.fromPrimitives(entity.getEmail()),
                        entity.getVerificationStatus(),
                        entity.getCreatedAt()
                ))
                .orElseThrow(InternNotFoundException::new);


    }

    @Override
    public DomainPage<Intern> findAll(int page, int size) {
        Page<InternEntity> pageResult = internRepository.findAll(PageRequest.of(page, size));

        List<Intern> interns = pageResult.getContent().stream()
                .map(entity -> Intern.fromPrimitives(
                        InternId.fromPrimitives(entity.getId().toString()),
                        InternName.fromPrimitives(entity.getName(), entity.getLastName()),
                        InternEmail.fromPrimitives(entity.getEmail()),
                        entity.getVerificationStatus(),
                        entity.getCreatedAt()
                ))
                .toList();

        return new DomainPage<>(
                interns,
                pageResult.getNumber(),
                pageResult.getSize(),
                pageResult.getTotalElements()
        );
    }
}
