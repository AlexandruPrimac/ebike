package be.kdg.springprojectebike.webapi.dto.request;

import java.util.List;
import java.util.UUID;

public record AddTestDto(
        UUID technicianId,
        UUID bikeId,
        List<UUID>plannedTestIds
) {
}
