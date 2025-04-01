package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.test.PlannedTest;
import be.kdg.springprojectebike.webapi.dto.response.PlannedTestDto;
import org.mapstruct.Mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface PlannedTestMapper {
    PlannedTestDto toPlannedTestDto(PlannedTest plannedTest);
}
