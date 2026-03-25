package com.pragma.report_api.infrastructure.entrypoints.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@AllArgsConstructor
@Data
@NoArgsConstructor
public class BootcampResponseDto {
    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;

}
