package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.test.FunctionalOperationTest;
import be.kdg.springprojectebike.domain.test.VisualInspectionTest;
import be.kdg.springprojectebike.webapi.dto.response.FunctionalOperationTestDto;
import be.kdg.springprojectebike.webapi.dto.response.VisualInspectionTestDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface FunctionalOperationTestMapper {
    @Mapping(target = "operationName", source = "functionalOperation.name")
    @Mapping(target = "functionStatus", source = "status")
    FunctionalOperationTestDto toDto(FunctionalOperationTest functionalOperationTest);
}
