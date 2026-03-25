package com.pragma.report_api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BootcampPersonModel {
    private Long id;
    private Long personId;
    private Long bootcampId;
}
