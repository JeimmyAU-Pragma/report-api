package com.pragma.report_api.infrastructure.adapters.persistence.document;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Document(collection = "bootcamp_reports")
public class BootcampReportDocument {

    @Id
    private String id;

    private Long bootcampId;
    private String name;
    private String description;
    private LocalDate launchDate;
    private Integer duration;

    private List<Long> capacityIds;

    private Integer capacityCount;
    private Integer technologyCount;
    private Integer enrolledPeopleCount;

    private LocalDateTime createdAt;
}