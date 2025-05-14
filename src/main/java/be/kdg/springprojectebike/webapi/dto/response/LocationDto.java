package be.kdg.springprojectebike.webapi.dto.response;

import java.util.UUID;

public record LocationDto(
        UUID uuid,
        String workshopName,
        String address,
        String city,
        String Country,
        String postalCode
) {
}
