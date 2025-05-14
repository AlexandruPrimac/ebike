package be.kdg.springprojectebike.webapi.dto.request.add;

import java.util.List;
import java.util.UUID;

public record AddTestDto(
        UUID technicianId,
        UUID bikeId,
        UUID locationId,
        List<UUID> plannedTestIds
) {
}
