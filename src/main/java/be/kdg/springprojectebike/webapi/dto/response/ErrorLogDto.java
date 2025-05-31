package be.kdg.springprojectebike.webapi.dto.response;

import be.kdg.springprojectebike.domain.errorlog.Severity;

import java.time.LocalDateTime;

public record ErrorLogDto(
        Long id,
        String category,
        Severity severity,
        String errorCode,
        LocalDateTime timestamp,
        boolean resolved,
        LocalDateTime resolutionTime
) {
}