package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import be.kdg.springprojectebike.webapi.dto.response.TestPlannedTestDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface TestPlannedTestMapper {

    @Mapping(target = "uuid", source = "uuid")
    @Mapping(target = "apiTestUuid", source = "apiTestUuid")
    @Mapping(target = "testUuid", source = "test.uuid")
    @Mapping(target = "plannedTestUuid", source = "plannedTest.uuid")
    @Mapping(target = "status", source = "status")
    TestPlannedTestDto toDto(TestPlannedTest testPlannedTest);
}