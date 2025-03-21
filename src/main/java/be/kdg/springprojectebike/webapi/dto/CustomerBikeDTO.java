package be.kdg.springprojectebike.webapi.dto;

import be.kdg.springprojectebike.domain.bike.enums.BikeSize;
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
    private BikeSize bikeSize;
    private Instant createdAt;
    private Instant updatedAt;
}
