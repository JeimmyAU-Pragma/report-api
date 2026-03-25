package com.pragma.report_api.infrastructure.adapters.persistence.mapper;

import com.pragma.report_api.domain.model.BootcampReportModel;
import com.pragma.report_api.infrastructure.adapters.persistence.document.BootcampReportDocument;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class BootcampReportMapper {

    public BootcampReportDocument toDocument(BootcampReportModel model) {

        BootcampReportDocument document = new BootcampReportDocument();

        document.setBootcampId(model.getBootcampId());
        document.setName(model.getName());
        document.setDescription(model.getDescription());
        document.setLaunchDate(model.getLaunchDate());
        document.setDuration(model.getDuration());
        document.setCapacityIds(model.getCapacityIds());
        document.setCapacityCount(model.getCapacityCount());
        document.setTechnologyCount(model.getTechnologyCount());
        document.setEnrolledPeopleCount(model.getEnrolledPeopleCount());
        document.setCreatedAt(LocalDateTime.now());

        return document;
    }
}