package com.pragma.report_api.infrastructure.adapters.persistence.repository;

import com.pragma.report_api.infrastructure.adapters.persistence.document.BootcampReportDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Mono;

public interface BootcampReportRepository extends ReactiveMongoRepository<BootcampReportDocument, String> {
    Mono<BootcampReportDocument> findByBootcampId(Long bootcampId);

}