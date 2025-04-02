package be.kdg.springprojectebike.webapi.dto.request.add;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AddTechnicianDto(
        @NotBlank String username,
        @NotBlank String firstName,
        @NotNull String lastName,
        @NotNull String email,
        @NotNull String password
) {
}
