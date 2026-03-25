package com.pragma.report_api.domain.spi;

import reactor.core.publisher.Flux;
import java.util.List;

public interface CapacityQueryServicePort {
    Flux<Long> findCapacitiesByIds(List<Long> capacityIds);
}
