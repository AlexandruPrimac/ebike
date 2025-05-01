package be.kdg.springprojectebike.webapi.dto.request.put;



public record PutTechnicianDto(
        String username,
        String firstName,
        String lastName,
        String email,
        String password
) {
}
