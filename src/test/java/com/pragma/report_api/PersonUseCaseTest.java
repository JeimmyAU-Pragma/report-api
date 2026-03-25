package com.pragma.report_api;

import com.pragma.report_api.domain.model.BootcampReportModel;
import com.pragma.report_api.domain.spi.BootcampReportPersistencePort;
import com.pragma.report_api.domain.usecase.BootcampReportUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BootcampReportUseCaseTest {

    @Mock
    private BootcampReportPersistencePort persistencePort;

    @InjectMocks
    private BootcampReportUseCase useCase;

    private BootcampReportModel model;

    @BeforeEach
    void setUp() {
        model = new BootcampReportModel();
    }

    @Test
    void saveBootcampReport_ShouldCallPersistencePortSave() {
        // Arrange
        when(persistencePort.save(model)).thenReturn(Mono.empty());

        // Act
        Mono<Void> result = useCase.saveBootcampReport(model);

        // Assert
        StepVerifier.create(result)
                .verifyComplete();

        verify(persistencePort, times(1)).save(model);
        verifyNoMoreInteractions(persistencePort);
    }

    @Test
    void saveBootcampReport_WhenPersistenceFails_ShouldReturnError() {
        // Arrange
        RuntimeException exception = new RuntimeException("Error saving report");
        when(persistencePort.save(model)).thenReturn(Mono.error(exception));

        // Act
        Mono<Void> result = useCase.saveBootcampReport(model);

        // Assert
        StepVerifier.create(result)
                .expectErrorMatches(error ->
                        error instanceof RuntimeException &&
                                error.getMessage().equals("Error saving report"))
                .verify();

        verify(persistencePort, times(1)).save(model);
        verifyNoMoreInteractions(persistencePort);
    }

    @Test
    void incrementEnrolledPeopleCount_ShouldCallPersistencePortIncrement() {
        // Arrange
        Long bootcampId = 1L;
        when(persistencePort.incrementEnrolledPeopleCount(bootcampId)).thenReturn(Mono.empty());

        // Act
        Mono<Void> result = useCase.incrementEnrolledPeopleCount(bootcampId);

        // Assert
        StepVerifier.create(result)
                .verifyComplete();

        verify(persistencePort, times(1)).incrementEnrolledPeopleCount(bootcampId);
        verifyNoMoreInteractions(persistencePort);
    }

    @Test
    void incrementEnrolledPeopleCount_WhenPersistenceFails_ShouldReturnError() {
        // Arrange
        Long bootcampId = 1L;
        RuntimeException exception = new RuntimeException("Error incrementing enrolled people");
        when(persistencePort.incrementEnrolledPeopleCount(bootcampId))
                .thenReturn(Mono.error(exception));

        // Act
        Mono<Void> result = useCase.incrementEnrolledPeopleCount(bootcampId);

        // Assert
        StepVerifier.create(result)
                .expectErrorMatches(error ->
                        error instanceof RuntimeException &&
                                error.getMessage().equals("Error incrementing enrolled people"))
                .verify();

        verify(persistencePort, times(1)).incrementEnrolledPeopleCount(bootcampId);
        verifyNoMoreInteractions(persistencePort);
    }
}