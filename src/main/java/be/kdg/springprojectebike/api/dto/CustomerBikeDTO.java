package be.kdg.springprojectebike.api.dto;

import be.kdg.springprojectebike.domain.bike.Bike;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class CustomerBikeDTO {

    private UUID uuid;
    private String bikeName;
    private String frameNumber;
    private String bikeSize;
    private double odometerReading;
    private Instant createdAt;
    private Instant updatedAt;
}
