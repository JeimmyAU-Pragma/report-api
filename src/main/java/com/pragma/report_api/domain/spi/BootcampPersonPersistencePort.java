package com.pragma.report_api.domain.spi;

import com.pragma.report_api.domain.model.BootcampPersonModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BootcampPersonPersistencePort {

    Mono<BootcampPersonModel> save(BootcampPersonModel model);

    Mono<Boolean> existsByPersonIdAndBootcampId(Long personId, Long bootcampId);

    Mono<Long> countByPersonId(Long personId);

    Flux<BootcampPersonModel> findByPersonId(Long personId);
}