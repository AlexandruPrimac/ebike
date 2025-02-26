package be.kdg.springprojectebike.api.dto;

import lombok.Getter;

import java.util.UUID;

@Getter
public class CreateCustomerBikeDTO {

    private String bikeName;
    private String frameNumber;
    private String bikeSize;
    private double odometerReading;
    private UUID bikeId;

}
