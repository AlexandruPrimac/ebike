package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.webapi.dto.response.CustomerDto;
import org.mapstruct.Mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface CustomerMapper {
    CustomerDto toCustomerDto(Customer customer);
}
