package be.kdg.springprojectebike.webapi.dto.response;

import java.util.UUID;

public record CustomerDto(
        UUID uuid,
        String username,
        String firstName,
        String lastName,
        String email
) {
}
