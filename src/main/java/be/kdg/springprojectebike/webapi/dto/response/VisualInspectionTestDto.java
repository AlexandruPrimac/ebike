package be.kdg.springprojectebike.webapi.dto.response;

import be.kdg.springprojectebike.domain.test.enums.ConditionStatus;

import java.util.UUID;

public record VisualInspectionTestDto(
        UUID uuid,
        String visualInspectionName,
        ConditionStatus conditionStatus,
        String remarks
) {
}
