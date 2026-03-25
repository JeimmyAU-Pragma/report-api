package com.pragma.report_api.infrastructure.entrypoints.mapper;


import com.pragma.report_api.domain.model.BootcampBasicModel;
import com.pragma.report_api.infrastructure.entrypoints.dto.BootcampResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BootcampDtoMapper {

    BootcampBasicModel toModel(BootcampResponseDto dto);
}