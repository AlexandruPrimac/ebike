package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.webapi.dto.response.BikeDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface BikeMapper {
    @Mapping(source = "motor.uuid", target = "motorUuid")
    @Mapping(source = "gearSystem.uuid", target = "gearSystemUuid")
    @Mapping(source = "createdBy.uuid", target = "createdByUuid")
    BikeDto toBikeDto(Bike bike);
}
