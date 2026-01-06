package com.georgesmadi.internship_platform.intern.infrastructure.controllers;

import com.georgesmadi.internship_platform.commons.domain.model.DomainPage;
import com.georgesmadi.internship_platform.intern.application.commands.CreateInternCommand;
import com.georgesmadi.internship_platform.intern.application.services.CreateInternUseCase;
import com.georgesmadi.internship_platform.intern.application.services.RetrieveAllInternsUseCase;
import com.georgesmadi.internship_platform.intern.application.services.RetrieveInternUseCase;
import com.georgesmadi.internship_platform.intern.infrastructure.controllers.dto.CreateInternRequest;
import com.georgesmadi.internship_platform.intern.infrastructure.controllers.dto.CreateInternResponse;
import com.georgesmadi.internship_platform.intern.infrastructure.controllers.dto.RetrieveAllInternsResponse;
import com.georgesmadi.internship_platform.intern.infrastructure.controllers.dto.RetrieveInternResponse;
import com.georgesmadi.internship_platform.intern.model.Intern;
import com.georgesmadi.internship_platform.intern.model.InternId;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/interns")
@AllArgsConstructor
public class InternController {

    private final CreateInternUseCase createInternUseCase;
    private final RetrieveInternUseCase retrieveInternUseCase;
    private final RetrieveAllInternsUseCase retrieveAllInternsUseCase;

    @PostMapping
    public ResponseEntity<CreateInternResponse> createIntern(@RequestBody CreateInternRequest request) {

        CreateInternCommand command = CreateInternCommand.create(
                request.name(),
                request.lastName(),
                request.email()
        );

        InternId internId = createInternUseCase.execute(command);
        CreateInternResponse response = CreateInternResponse.create(internId.getValue().toString());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{internId}")
    public ResponseEntity<RetrieveInternResponse> retrieveIntern(@PathVariable String internId) {
        Intern intern = retrieveInternUseCase.execute(internId);
        RetrieveInternResponse response = RetrieveInternResponse.create(intern);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    public ResponseEntity<RetrieveAllInternsResponse> retrieveAllInterns(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        DomainPage<Intern> interns = retrieveAllInternsUseCase.execute(page, size);
        RetrieveAllInternsResponse response = RetrieveAllInternsResponse.create(interns);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
