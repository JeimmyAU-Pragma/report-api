package com.pragma.report_api.domain.usecase;

import com.pragma.report_api.domain.api.BootcampReportServicePort;
import com.pragma.report_api.domain.model.BootcampReportModel;
import com.pragma.report_api.domain.spi.BootcampReportPersistencePort;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class BootcampReportUseCase implements BootcampReportServicePort {

    private final BootcampReportPersistencePort persistencePort;

    @Override
    public Mono<Void> saveBootcampReport(BootcampReportModel model) {
        return persistencePort.save(model);
    }


    public Mono<Void> incrementEnrolledPeopleCount(Long bootcampId) {
        return persistencePort.incrementEnrolledPeopleCount(bootcampId);
    }

}