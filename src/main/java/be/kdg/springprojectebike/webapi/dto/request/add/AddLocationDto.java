package be.kdg.springprojectebike.webapi.dto.request.add;

public record AddLocationDto(
         String workshopName,
         String address,
         String city,
         String Country,
         String postalCode
) {
}
