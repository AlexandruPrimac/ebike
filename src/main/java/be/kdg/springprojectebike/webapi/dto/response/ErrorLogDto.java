package be.kdg.springprojectebike.webapi.dto.response;

import be.kdg.springprojectebike.domain.errorlog.Severity;

import java.time.LocalDateTime;

public record ErrorLogDto(
        Long id,
        String category,
        Severity severity,
        String errorCode,
        String description,
        LocalDateTime timestamp,
        String testBenchId,
        boolean resolved,
        LocalDateTime resolutionTime
) {
}