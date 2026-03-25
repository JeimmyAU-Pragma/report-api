package com.pragma.report_api.domain.event;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonEnrolledEvent {
    private Long personId;
    private Long bootcampId;
}