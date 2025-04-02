package be.kdg.springprojectebike.webapi.dto.response;

import be.kdg.springprojectebike.domain.test.enums.TestStatus;

import java.time.Instant;
import java.util.UUID;

public record TestDto(
        UUID uuid,
        TestStatus testStatus,
        UUID customerBikeId,
        UUID technicianId,
        UUID locationId,
        UUID scoreId,
        Instant createdAt,
        Instant updatedAt
) {
}
