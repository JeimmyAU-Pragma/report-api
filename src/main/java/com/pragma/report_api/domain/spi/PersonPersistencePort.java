package com.pragma.report_api.domain.spi;

import com.pragma.report_api.domain.model.PersonModel;
import reactor.core.publisher.Mono;

public interface PersonPersistencePort {
    Mono<PersonModel> savePerson(PersonModel personModel);

    Mono<Boolean> existsById(Long personId);
}
