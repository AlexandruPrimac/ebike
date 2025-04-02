package be.kdg.springprojectebike.webapi.dto.response;

import be.kdg.springprojectebike.domain.bike.enums.DriveType;
import java.util.UUID;

public record BikeDto(
        UUID uuid,
        String brandName,
        String modelName,
        DriveType driveType,
        UUID motorUuid,
        UUID gearSystemUuid,
        UUID createdByUuid
) {
}
