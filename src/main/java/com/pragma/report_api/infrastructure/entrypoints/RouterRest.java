package com.pragma.report_api.infrastructure.entrypoints;

import com.pragma.report_api.infrastructure.entrypoints.dto.BootcampReportRequestDto;
import com.pragma.report_api.infrastructure.entrypoints.handler.BootcampReportHandler;
import com.pragma.report_api.infrastructure.entrypoints.util.APIResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

        @Bean
        @RouterOperations({
                @RouterOperation(
                        path = "/reports/bootcamps",
                        method = org.springframework.web.bind.annotation.RequestMethod.POST,
                        beanClass = BootcampReportHandler.class,
                        beanMethod = "saveBootcampReport",
                        operation = @Operation(
                                operationId = "saveBootcampReport",
                                summary = "Registrar reporte de bootcamp",
                                description = "Registra en la base de reportes toda la informacion del bootcamp y sus metricas: cantidad de capacidades, tecnologias e inscritos.",
                                requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                                        required = true,
                                        content = @Content(
                                                mediaType = "application/json",
                                                schema = @Schema(implementation = BootcampReportRequestDto.class)
                                        )
                                ),
                                responses = {
                                        @ApiResponse(responseCode = "202", description = "Reporte recibido para procesamiento"),
                                        @ApiResponse(responseCode = "400", description = "Solicitud invalida",
                                                content = @Content(schema = @Schema(implementation = APIResponse.class)))
                                }
                        )
                )
        })
        public RouterFunction<ServerResponse> routes(BootcampReportHandler handler) {
            return route(
                    POST("/reports/bootcamps"),
                    handler::saveBootcampReport
            );
        }
    }

