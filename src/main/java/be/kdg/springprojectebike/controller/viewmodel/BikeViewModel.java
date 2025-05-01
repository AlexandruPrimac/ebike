package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.bike.enums.DriveType;

import java.time.Instant;
import java.util.UUID;

public record BikeViewModel(
        UUID uuid,
        String brandName,
        String modelName,
        DriveType driveType,
        UUID motorId,
        UUID gearSystemId,
        UUID createdById,
        Instant createdAt,
        Instant updatedAt
) {
    public static BikeViewModel from(Bike bike) {
        return new BikeViewModel(
                bike.getUuid(),
                bike.getBrandName(),
                bike.getModelName(),
                bike.getDriveType(),
                bike.getMotor() != null ? bike.getMotor().getUuid() : null,
                bike.getGearSystem() != null ? bike.getGearSystem().getUuid() : null,
                bike.getCreatedBy() != null ? bike.getCreatedBy().getUuid() : null,
                bike.getCreatedAt(),
                bike.getUpdatedAt()
        );
    }
}