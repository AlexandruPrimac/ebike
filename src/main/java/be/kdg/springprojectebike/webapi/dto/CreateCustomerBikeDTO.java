package be.kdg.springprojectebike.webapi.dto;

import be.kdg.springprojectebike.domain.bike.enums.BikeSize;
import lombok.Getter;

import java.util.UUID;

@Getter
public class CreateCustomerBikeDTO {

    private String bikeName;
    private String frameNumber;
    private BikeSize bikeSize;
    private Double odometerReading;
    private UUID bikeId;

}
