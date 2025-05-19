package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.user.Admin;
import be.kdg.springprojectebike.webapi.dto.response.AdminDto;
import org.mapstruct.Mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface AdminMapper {
    AdminDto toAdminDto(Admin admin);
}
