package com.pragma.report_api.infrastructure.entrypoints.handler;

import com.pragma.report_api.domain.api.BootcampReportServicePort;
import com.pragma.report_api.domain.model.BootcampReportModel;
import com.pragma.report_api.infrastructure.entrypoints.dto.BootcampReportRequestDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class BootcampReportHandler {

    private final BootcampReportServicePort servicePort;

    public Mono<ServerResponse> saveBootcampReport(ServerRequest request) {
        return request.bodyToMono(BootcampReportRequestDto.class)
                .map(dto -> new BootcampReportModel(
                        dto.getBootcampId(),
                        dto.getName(),
                        dto.getDescription(),
                        dto.getLaunchDate(),
                        dto.getDuration(),
                        dto.getCapacityIds(),
                        dto.getCapacityCount(),
                        dto.getTechnologyCount(),
                        dto.getEnrolledPeopleCount()
                ))
                .doOnNext(model -> servicePort.saveBootcampReport(model)
                        .doOnError(e -> log.error("Error guardando reporte de bootcamp con id: {}", model.getBootcampId(), e))
                        .onErrorResume(e -> Mono.empty())
                        .subscribe()
                )
                .then(ServerResponse.accepted()
                        .contentType(MediaType.APPLICATION_JSON)
                        .build());
    }
}
