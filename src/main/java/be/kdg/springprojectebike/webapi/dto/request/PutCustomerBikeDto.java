package be.kdg.springprojectebike.webapi.dto.request;

import be.kdg.springprojectebike.domain.bike.enums.BikeSize;

public record PutCustomerBikeDto(
        String bikeName,
        String frameNumber,
        BikeSize bikeSize,
        Double odometerReading
) {
}
