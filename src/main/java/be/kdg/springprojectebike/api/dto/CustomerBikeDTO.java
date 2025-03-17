package be.kdg.springprojectebike.api.dto;

import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.bike.enums.BikeSize;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class CustomerBikeDTO {

    @Getter
    private UUID uuid;
    private String bikeName;
    private String frameNumber;
    private BikeSize bikeSize;
    private Double odometerReading;
    private Instant createdAt;
    private Instant updatedAt;
}
