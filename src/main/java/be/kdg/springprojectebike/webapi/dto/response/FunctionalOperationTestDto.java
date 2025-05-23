package be.kdg.springprojectebike.webapi.dto.response;

import be.kdg.springprojectebike.domain.test.enums.FunctionStatus;

import java.util.UUID;

public record FunctionalOperationTestDto(
        UUID uuid,
        String operationName,
        FunctionStatus functionStatus
) {
}
