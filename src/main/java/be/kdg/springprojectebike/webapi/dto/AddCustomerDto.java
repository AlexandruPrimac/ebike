package be.kdg.springprojectebike.webapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AddCustomerDto(@NotBlank
                             String username,
                             @NotBlank
                             String firstName,
                             @NotNull
                             String lastName,
                             @NotNull String email,
                             @NotNull String password) {
}
