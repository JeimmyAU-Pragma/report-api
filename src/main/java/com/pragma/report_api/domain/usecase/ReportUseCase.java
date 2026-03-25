package com.pragma.report_api.domain.usecase;

import com.pragma.report_api.domain.api.ReportServicePort;
import com.pragma.report_api.domain.enums.TechnicalMessage;
import com.pragma.report_api.domain.exceptions.BusinessException;
import com.pragma.report_api.domain.model.BootcampBasicModel;
import com.pragma.report_api.domain.model.BootcampPersonModel;
import com.pragma.report_api.domain.model.PersonModel;
import com.pragma.report_api.domain.spi.BootcampPersonPersistencePort;
import com.pragma.report_api.domain.spi.BootcampQueryServicePort;
import com.pragma.report_api.domain.spi.PersonPersistencePort;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
public class ReportUseCase implements ReportServicePort {

    private final PersonPersistencePort personPersistencePort;
    private final BootcampPersonPersistencePort bootcampPersonPersistencePort;
    private final BootcampQueryServicePort bootcampQueryServicePort;

    @Override
    public Mono<Void> enrollBootcamp(Long personId, Long bootcampId) {
        return personPersistencePort.existsById(personId)
                .flatMap(personExists -> {
                    if (Boolean.FALSE.equals(personExists)) {
                        return Mono.error(new BusinessException(TechnicalMessage.PERSON_NOT_FOUND));
                    }
                    return bootcampPersonPersistencePort.existsByPersonIdAndBootcampId(personId, bootcampId);
                })
                .flatMap(alreadyEnrolled -> {
                    if (Boolean.TRUE.equals(alreadyEnrolled)) {
                        return Mono.error(new BusinessException(TechnicalMessage.PERSON_ALREADY_ENROLLED));
                    }
                    return bootcampPersonPersistencePort.countByPersonId(personId);
                })
                .flatMap(count -> {
                    if (count >= 5) {
                        return Mono.error(new BusinessException(TechnicalMessage.PERSON_MAX_BOOTCAMPS_REACHED));
                    }
                    return bootcampQueryServicePort.findById(bootcampId);
                })
                .switchIfEmpty(Mono.error(new BusinessException(TechnicalMessage.BOOTCAMP_NOT_FOUND)))
                .flatMap(newBootcamp ->
                        bootcampPersonPersistencePort.findByPersonId(personId)
                                .flatMap(enrollment ->
                                        bootcampQueryServicePort.findById(enrollment.getBootcampId())
                                )
                                .collectList()
                                .flatMap(existingBootcamps ->
                                        validateNoOverlapAndSave(personId, bootcampId, newBootcamp, existingBootcamps)
                                )
                );
    }

    private Mono<Void> validateNoOverlapAndSave(
            Long personId,
            Long bootcampId,
            BootcampBasicModel newBootcamp,
            List<BootcampBasicModel> existingBootcamps
    ) {
        boolean overlap = existingBootcamps.stream()
                .anyMatch(existing -> datesOverlap(
                        newBootcamp.getStartDate(),
                        newBootcamp.getEndDate(),
                        existing.getStartDate(),
                        existing.getEndDate()
                ));

        if (overlap) {
            return Mono.error(new BusinessException(TechnicalMessage.BOOTCAMP_DATE_OVERLAP));
        }

        return bootcampPersonPersistencePort.save(
                new BootcampPersonModel(null, personId, bootcampId)
        ).then();
    }

    private boolean datesOverlap(
            LocalDate newStart,
            LocalDate newEnd,
            LocalDate existingStart,
            LocalDate existingEnd
    ) {
        return !newStart.isAfter(existingEnd) && !newEnd.isBefore(existingStart);
    }

    @Override
    public Mono<PersonModel> registerPerson(PersonModel personModel) {
        return personPersistencePort.savePerson(personModel);
    }

}