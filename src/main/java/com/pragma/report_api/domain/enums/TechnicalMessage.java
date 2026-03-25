package com.pragma.report_api.domain.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum TechnicalMessage {

    INTERNAL_ERROR("500","Something went wrong, please try again", ""),
    INTERNAL_ERROR_IN_ADAPTERS("PRC501","Something went wrong in adapters, please try again", ""),
    INVALID_REQUEST("400", "Bad Request, please verify data", ""),
    INVALID_PARAMETERS(INVALID_REQUEST.getCode(), "Bad Parameters, please verify data", ""),

    PERSON_NOT_FOUND("404", "Person not found", "personId"),
    BOOTCAMP_NOT_FOUND("404", "Bootcamp not found", "bootcampId"),
    PERSON_ALREADY_ENROLLED("400", "Person is already enrolled in this bootcamp", "bootcampId"),
    PERSON_MAX_BOOTCAMPS_REACHED("400", "A person can only be enrolled in 5 bootcamps at the same time", "personId"),
    BOOTCAMP_DATE_OVERLAP("400", "Bootcamp dates overlap with another enrolled bootcamp", "bootcampId");


    private final String code;
    private final String message;
    private final String param;
}