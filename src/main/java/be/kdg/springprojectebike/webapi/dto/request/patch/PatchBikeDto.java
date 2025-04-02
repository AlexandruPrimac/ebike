package be.kdg.springprojectebike.webapi.dto.request.patch;

import be.kdg.springprojectebike.domain.bike.enums.DriveType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record PatchBikeDto(
        @NotBlank @Size(min = 3, max = 50) String brandName,
        @NotBlank @Size(min = 3, max = 50) String modelName,
        @NotNull DriveType driveType,
        @NotNull UUID motorUuid,
        @NotNull UUID gearSystemUuid
) {
}
