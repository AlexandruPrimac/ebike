package be.kdg.springprojectebike.webapi.dto.response;

import java.time.Instant;
import java.util.UUID;

public record ReportDto(
        UUID uuid,
        Instant createdAt,
        Instant updatedAt
) {
}
