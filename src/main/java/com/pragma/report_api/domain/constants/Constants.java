package com.pragma.report_api.domain.constants;

public final class Constants {

    private Constants() {
    }

    public static final String BOOTCAMP_REPORT_NOT_FOUND = "Bootcamp report not found";
    public static final String PERSONS_PATH_SEGMENT = "/persons";
    public static final String BOOTCAMPS_PATH_SEGMENT = "/bootcamps";
    public static final String REGISTER_PATH_SEGMENT = "/register";
    public static final String PERSON_ID_PATH_VARIABLE = "personId";
    public static final String BOOTCAMP_ID_PATH_VARIABLE = "bootcampId";
    public static final String PERSON_ID_PATH_PARAMETER = "/{" + PERSON_ID_PATH_VARIABLE + "}";
    public static final String BOOTCAMP_ID_PATH_PARAMETER = "/{" + BOOTCAMP_ID_PATH_VARIABLE + "}";
    public static final String ENROLL_BOOTCAMP_PATH = PERSONS_PATH_SEGMENT + PERSON_ID_PATH_PARAMETER
            + BOOTCAMPS_PATH_SEGMENT + BOOTCAMP_ID_PATH_PARAMETER;
    public static final String REGISTER_PERSON_PATH = PERSONS_PATH_SEGMENT + REGISTER_PATH_SEGMENT;
    public static final String ENROLLMENT_COMPLETED_SUCCESSFULLY = "Enrollment completed successfully";
    public static final String ENROLL_BOOTCAMP_SUMMARY = "Enroll a person into a bootcamp";
    public static final String REGISTER_PERSON_SUMMARY = "Register a person";
    public static final String BUSINESS_VALIDATION_ERROR = "Business validation error";
    public static final String PERSON_OR_BOOTCAMP_NOT_FOUND = "Person or bootcamp not found";
    public static final String PERSON_ID_PARAMETER_DESCRIPTION = "Identifier of the person to enroll";
    public static final String BOOTCAMP_ID_PARAMETER_DESCRIPTION = "Identifier of the target bootcamp";
}
