package com.pragma.report_api.application.config;

import com.pragma.report_api.domain.api.BootcampReportServicePort;
import com.pragma.report_api.domain.spi.BootcampReportPersistencePort;
import com.pragma.report_api.domain.usecase.BootcampReportUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCasesConfig {

        @Bean
        public BootcampReportServicePort bootcampReportServicePort(
                BootcampReportPersistencePort persistencePort) {

                return new BootcampReportUseCase(persistencePort);
        }
}