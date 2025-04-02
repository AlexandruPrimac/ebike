package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.location.Location;

import java.time.Instant;
import java.util.UUID;

public record LocationViewModel(
        UUID uuid,
        String workshopName,
        String address,
        String city,
        String country,
        String postalCode,
        Instant createdAt,
        Instant updatedAt
) {
    public static LocationViewModel from(Location location) {
        return new LocationViewModel(
                location.getUuid(),
                location.getWorkshopName(),
                location.getAddress(),
                location.getCity(),
                location.getCountry(),
                location.getPostalCode(),
                location.getCreatedAt(),
                location.getUpdatedAt()
        );
    }
}