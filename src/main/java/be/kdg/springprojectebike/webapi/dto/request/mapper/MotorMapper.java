package be.kdg.springprojectebike.webapi.dto.request.mapper;

import be.kdg.springprojectebike.domain.bike.Motor;
import be.kdg.springprojectebike.webapi.dto.request.MotorDto;
import org.mapstruct.Mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface MotorMapper {
    MotorDto toMotorDto(Motor motor);
}
