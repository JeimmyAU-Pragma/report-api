package com.pragma.report_api.infrastructure.entrypoints.dto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "BootcampReportRequest", description = "Payload para registrar reporte de bootcamp")
public class BootcampReportRequestDto {
    @Schema(example = "101", description = "Identificador del bootcamp")
    private Long bootcampId;

    @Schema(example = "Bootcamp Backend Java", description = "Nombre del bootcamp")
    private String name;

    @Schema(example = "Programa intensivo backend", description = "Descripcion del bootcamp")
    private String description;

    @Schema(example = "2026-03-25", description = "Fecha de lanzamiento")
    private LocalDate launchDate;

    @Schema(example = "120", description = "Duracion en horas")
    private Integer duration;

    @Schema(example = "[1,2,3]", description = "Ids de capacidades asociadas")
    private List<Long> capacityIds;

    @Schema(example = "3", description = "Cantidad de capacidades")
    private Integer capacityCount;

    @Schema(example = "8", description = "Cantidad de tecnologias")
    private Integer technologyCount;

    @Schema(example = "45", description = "Cantidad de personas inscritas")
    private Integer enrolledPeopleCount;
}

