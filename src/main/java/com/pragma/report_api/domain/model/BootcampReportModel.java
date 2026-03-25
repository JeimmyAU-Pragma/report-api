package com.pragma.report_api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BootcampReportModel {

    private Long bootcampId;
    private String name;
    private String description;
    private LocalDate launchDate;
    private Integer duration;
    private List<Long> capacityIds;
    private Integer capacityCount;
    private Integer technologyCount;
    private Integer enrolledPeopleCount;
}
