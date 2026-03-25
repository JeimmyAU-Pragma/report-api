package com.pragma.report_api.domain.spi;

import com.pragma.report_api.domain.model.BootcampBasicModel;
import reactor.core.publisher.Mono;

public interface BootcampQueryServicePort {

    Mono<BootcampBasicModel> findById(Long bootcampId);
}