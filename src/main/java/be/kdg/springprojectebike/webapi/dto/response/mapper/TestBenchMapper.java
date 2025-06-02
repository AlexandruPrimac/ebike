package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import be.kdg.springprojectebike.webapi.dto.response.TestBenchDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface TestBenchMapper {

    @Mapping(target = "type", source = "plannedTest.testName")
    @Mapping(target = "batteryCapacity", source = "test.customerBike.battery.maxCapacity")
    @Mapping(target = "maxSupport", source = "test.customerBike.bike.motor.maxSupport")
    @Mapping(target = "enginePowerMax", source = "test.customerBike.bike.motor.maxMotorPower")
    @Mapping(target = "enginePowerNominal", source = "test.customerBike.bike.motor.nominalMotorPower")
    @Mapping(target = "engineTorque", source = "test.customerBike.bike.motor.motorTorque")
    TestBenchDto toDto(TestPlannedTest testPlannedTest);
}
