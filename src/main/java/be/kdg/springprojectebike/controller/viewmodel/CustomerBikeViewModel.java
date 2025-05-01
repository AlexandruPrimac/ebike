package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.bike.enums.BikeSize;

import java.time.Instant;
import java.util.UUID;

public record CustomerBikeViewModel(
        UUID uuid,
        String bikeName,
        String frameNumber,
        BikeSize bikeSize,
        double odometerReading,
        UUID batteryId,
        UUID customerId,
        UUID bikeId,
        Instant createdAt,
        Instant updatedAt
) {
    public static CustomerBikeViewModel from(CustomerBike customerBike) {
        return new CustomerBikeViewModel(
                customerBike.getUuid(),
                customerBike.getBikeName(),
                customerBike.getFrameNumber(),
                customerBike.getBikeSize(),
                customerBike.getOdometerReading(),
                customerBike.getBattery() != null ? customerBike.getBattery().getUuid() : null,
                customerBike.getCustomer() != null ? customerBike.getCustomer().getUuid() : null,
                customerBike.getBike() != null ? customerBike.getBike().getUuid() : null,
                customerBike.getCreatedAt(),
                customerBike.getUpdatedAt()
        );
    }
}