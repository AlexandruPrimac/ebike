package be.kdg.springprojectebike.api.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CustomerBikeDTO {

    private UUID uuid;
    private String bikeName;
    private String frameNumber;
    private String bikeSize;
    private double odometerReading;

}
