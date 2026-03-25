package com.pragma.report_api.infrastructure.webclient;

import com.pragma.report_api.domain.enums.TechnicalMessage;
import com.pragma.report_api.domain.exceptions.BusinessException;
import com.pragma.report_api.domain.model.BootcampBasicModel;
import com.pragma.report_api.domain.spi.BootcampQueryServicePort;
import com.pragma.report_api.infrastructure.entrypoints.dto.BootcampResponseDto;
import com.pragma.report_api.infrastructure.entrypoints.mapper.BootcampDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class BootcampWebClientAdapter implements BootcampQueryServicePort {

    private static final String BOOTCAMP_BY_ID_URI = "/bootcamps/{id}";

    private final WebClient bootcampWebClient;
    private final BootcampDtoMapper bootcampDtoMapper;

    @Override
    public Mono<BootcampBasicModel> findById(Long bootcampId) {
        return bootcampWebClient.get()
                .uri(BOOTCAMP_BY_ID_URI, bootcampId)
                .retrieve()
                .onStatus(
                        HttpStatusCode::is4xxClientError,
                        response -> Mono.error(new BusinessException(TechnicalMessage.BOOTCAMP_NOT_FOUND))
                )
                .bodyToMono(BootcampResponseDto.class)
                .map(bootcampDtoMapper::toModel);
    }
}