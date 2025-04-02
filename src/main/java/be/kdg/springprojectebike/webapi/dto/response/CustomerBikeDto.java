package be.kdg.springprojectebike.webapi.dto.response;

import be.kdg.springprojectebike.domain.bike.enums.BikeSize;

import java.time.Instant;
import java.util.UUID;

public record CustomerBikeDto(
        UUID uuid,
        String bikeName,
        String frameNumber,
        BikeSize bikeSize,
        Instant createdAt,
        Instant updatedAt
) {
}
