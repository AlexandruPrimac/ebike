package be.kdg.springprojectebike.webapi.dto.request.patch;

public record PatchCustomerDto(
        String username,
        String firstName,
        String lastName,
        String email,
        String password
) {
}
