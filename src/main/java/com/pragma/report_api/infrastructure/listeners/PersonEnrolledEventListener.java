package com.pragma.report_api.infrastructure.listeners;

import com.pragma.report_api.domain.event.PersonEnrolledEvent;
import com.pragma.report_api.domain.usecase.BootcampReportUseCase;
import com.pragma.report_api.infrastructure.configuration.RabbitMQConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PersonEnrolledEventListener {

    private final BootcampReportUseCase bootcampReportUseCase;

    @RabbitListener(queues = RabbitMQConfig.PERSON_ENROLLED_QUEUE)
    public void handlePersonEnrolled(PersonEnrolledEvent event) {
        log.info("Evento recibido para bootcampId={}", event.getBootcampId());

        bootcampReportUseCase.incrementEnrolledPeopleCount(event.getBootcampId())
                .doOnSuccess(unused ->
                        log.info("enrolledPeopleCount incrementado para bootcampId={}", event.getBootcampId()))
                .doOnError(error ->
                        log.error("Error actualizando enrolledPeopleCount para bootcampId={}", event.getBootcampId(), error))
                .subscribe();
    }
}