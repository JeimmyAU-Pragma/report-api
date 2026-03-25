package com.pragma.report_api.infrastructure.adapters.persistence;

import com.pragma.report_api.domain.model.BootcampReportModel;
import com.pragma.report_api.domain.spi.BootcampReportPersistencePort;
import com.pragma.report_api.infrastructure.adapters.persistence.mapper.BootcampReportMapper;
import com.pragma.report_api.infrastructure.adapters.persistence.repository.BootcampReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import static com.pragma.report_api.domain.constants.Constants.BOOTCAMP_REPORT_NOT_FOUND;

@Component
@RequiredArgsConstructor
public class BootcampReportPersistenceAdapter  implements BootcampReportPersistencePort {

    private final BootcampReportRepository repository;
    private final BootcampReportMapper mapper;

    @Override
    public Mono<Void> save(BootcampReportModel model) {
        return repository.save(mapper.toDocument(model))
                .then();
    }

    @Override
    public Mono<Void> incrementEnrolledPeopleCount(Long bootcampId) {
        return repository.findByBootcampId(bootcampId)
                .switchIfEmpty(Mono.error(new RuntimeException(BOOTCAMP_REPORT_NOT_FOUND)))
                .flatMap(document -> {
                    Integer currentCount = document.getEnrolledPeopleCount();

                    if (currentCount == null) {
                        currentCount = 0;
                    }

                    document.setEnrolledPeopleCount(currentCount + 1);
                    return repository.save(document);
                })
                .then();
    }
}