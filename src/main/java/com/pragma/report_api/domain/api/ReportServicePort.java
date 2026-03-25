package com.pragma.report_api.domain.api;

import com.pragma.report_api.domain.model.PersonModel;
import reactor.core.publisher.Mono;

public interface ReportServicePort {
    Mono<Void> enrollBootcamp(Long personId, Long bootcampId);
    Mono<PersonModel> registerPerson(PersonModel personModel);
}
