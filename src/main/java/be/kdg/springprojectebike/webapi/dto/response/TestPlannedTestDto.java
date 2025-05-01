package be.kdg.springprojectebike.webapi.dto.response;

import be.kdg.springprojectebike.domain.test.enums.PlannedTestStatus;

import java.util.UUID;

public record TestPlannedTestDto(
        UUID uuid,
        UUID apiTestUuid,
        UUID testUuid,
        UUID plannedTestUuid,
        PlannedTestStatus status
) {
}
