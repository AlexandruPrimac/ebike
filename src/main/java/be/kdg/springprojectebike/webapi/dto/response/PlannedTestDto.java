package be.kdg.springprojectebike.webapi.dto.response;

import be.kdg.springprojectebike.domain.test.enums.TestDuration;

import java.util.UUID;

public record PlannedTestDto(
        UUID uuid,
        String testName,
        TestDuration testDuration
) {
}
