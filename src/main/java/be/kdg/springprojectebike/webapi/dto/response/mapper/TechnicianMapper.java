package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.webapi.dto.response.TechnicianDto;
import org.mapstruct.Mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)

public interface TechnicianMapper {
    TechnicianDto toTechnicianDto(Technician technician);
}
