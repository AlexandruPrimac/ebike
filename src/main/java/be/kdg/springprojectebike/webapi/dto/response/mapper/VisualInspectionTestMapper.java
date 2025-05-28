package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.test.VisualInspectionTest;
import be.kdg.springprojectebike.webapi.dto.response.VisualInspectionTestDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface VisualInspectionTestMapper {
    @Mapping(target = "visualInspectionName", source = "visualInspection.name")
    @Mapping(target = "conditionStatus", source = "status")
    VisualInspectionTestDto toDto(VisualInspectionTest visualInspectionTest);
}
