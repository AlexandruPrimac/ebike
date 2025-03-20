package be.kdg.springprojectebike.api.dto.mapper;

import be.kdg.springprojectebike.api.dto.TestDTO;
import be.kdg.springprojectebike.domain.test.Test;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TestMapper {
    TestMapper INSTANCE = Mappers.getMapper(TestMapper.class);

    @Mapping(source = "customerBike.uuid", target = "customerBikeId")
    @Mapping(source = "technician.uuid", target = "technicianId")
    @Mapping(source = "score.uuid", target = "scoreId")
    @Mapping(source = "location.uuid", target = "locationId")
    TestDTO toDTO(Test test);

    @Mapping(source = "customerBikeId", target = "customerBike.uuid")
    @Mapping(source = "technicianId", target = "technician.uuid")
    @Mapping(source = "scoreId", target = "score.uuid")
    @Mapping(source = "locationId", target = "location.uuid")
    Test toEntity(TestDTO testDTO);
}