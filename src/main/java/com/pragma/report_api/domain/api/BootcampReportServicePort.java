package com.pragma.report_api.domain.api;

import com.pragma.report_api.domain.model.BootcampReportModel;
import reactor.core.publisher.Mono;

public interface BootcampReportServicePort {

    Mono<Void> saveBootcampReport(BootcampReportModel model);
    Mono<Void> incrementEnrolledPeopleCount(Long bootcampId);

}