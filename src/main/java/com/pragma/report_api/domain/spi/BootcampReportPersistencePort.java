package com.pragma.report_api.domain.spi;

import com.pragma.report_api.domain.model.BootcampReportModel;
import reactor.core.publisher.Mono;

public interface BootcampReportPersistencePort {

    Mono<Void> save(BootcampReportModel model);

    Mono<Void> incrementEnrolledPeopleCount(Long bootcampId);

}