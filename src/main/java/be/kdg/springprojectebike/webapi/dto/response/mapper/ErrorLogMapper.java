package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.errorlog.ErrorLog;
import be.kdg.springprojectebike.webapi.dto.response.ErrorLogDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface ErrorLogMapper {

    @Mapping(source = "category.name", target = "category")
    @Mapping(source = "severity", target = "severity")
    ErrorLogDto toDto(ErrorLog errorLog);
}