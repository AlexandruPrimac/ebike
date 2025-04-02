package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.bike.GearSystem;
import be.kdg.springprojectebike.webapi.dto.response.GearSystemDto;
import org.mapstruct.Mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface GearSystemMapper {
    GearSystemDto toGearSystemDto(GearSystem gearSystem);
}
