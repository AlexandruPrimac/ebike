package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.webapi.dto.response.CustomerBikeDto;
import org.mapstruct.Mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface CustomerBikeMapper {
    CustomerBikeDto toCustomerBikeDto(CustomerBike customerBike);
}
