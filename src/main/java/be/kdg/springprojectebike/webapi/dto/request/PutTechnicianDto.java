package be.kdg.springprojectebike.webapi.dto.request;



public record PutTechnicianDto(
        String username,
        String firstName,
        String lastName,
        String email,
        String password
) {
}
