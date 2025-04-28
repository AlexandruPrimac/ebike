package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.webapi.dto.response.TestDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface TestMapper {

    @Mapping(source = "customerBike.uuid", target = "customerBikeId")
    @Mapping(source = "technician.uuid", target = "technicianId")
    @Mapping(source = "score.uuid", target = "scoreId")
    @Mapping(source = "location.uuid", target = "locationId")


    TestDto toTestDto(Test test);
}
