package be.kdg.springprojectebike.webapi.dto.response;

public record CustomerDto(
        String username,
        String firstName,
        String lastName,
        String email
) {
}
