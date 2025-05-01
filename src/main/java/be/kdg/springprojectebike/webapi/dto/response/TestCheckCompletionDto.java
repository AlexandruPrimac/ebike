package be.kdg.springprojectebike.webapi.dto.response;

public record TestCheckCompletionDto(
        boolean updateSuccess,
        boolean allChecksDone
) {}