package com.georgesmadi.internship_platform.intern.infrastructure.configurations;

import com.georgesmadi.internship_platform.intern.application.services.CreateInternUseCase;
import com.georgesmadi.internship_platform.intern.application.services.RetrieveAllInternsUseCase;
import com.georgesmadi.internship_platform.intern.application.services.RetrieveInternUseCase;
import com.georgesmadi.internship_platform.intern.model.repositories.InternRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InternConfiguration {

    @Bean
    public CreateInternUseCase createInternUseCase(InternRepository internRepository) {
        return new CreateInternUseCase(internRepository);
    }

    @Bean
    public RetrieveInternUseCase retrieveInternUseCase(InternRepository internRepository) {
        return new RetrieveInternUseCase(internRepository);
    }

    @Bean
    public RetrieveAllInternsUseCase retrieveAllInternsUseCase(InternRepository internRepository) {
        return new RetrieveAllInternsUseCase(internRepository);
    }
}
