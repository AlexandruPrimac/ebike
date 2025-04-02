package be.kdg.springprojectebike.webapi.dto.request.add;

import be.kdg.springprojectebike.domain.bike.enums.BikeSize;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record AddCustomerBikeDto(
        @NotBlank(message = "Bike name cannot be blank")
        String bikeName,

        @NotBlank(message = "Frame number cannot be blank")
        String frameNumber,

        @NotNull(message = "Bike size cannot be null")
        BikeSize bikeSize,

        @NotNull(message = "Odometer reading cannot be null")
        Double odometerReading,

        @NotNull(message = "Bike ID cannot be null")
        UUID bikeId
) {
}