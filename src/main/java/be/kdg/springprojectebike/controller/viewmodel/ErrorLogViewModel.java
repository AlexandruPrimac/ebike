package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.errorlog.ErrorLog;
import be.kdg.springprojectebike.domain.errorlog.Severity;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorLogViewModel(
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
    public static ErrorLogViewModel from(ErrorLog errorLog) {
        if (errorLog == null) {
            return null;
        }
        return new ErrorLogViewModel(
                errorLog.getId(),
                errorLog.getCategory().getName(),
                errorLog.getSeverity(),
                errorLog.getErrorCode(),
                errorLog.getDescription(),
                errorLog.getTimestamp(),
                errorLog.getTestBenchId(),
                errorLog.isResolved(),
                errorLog.getResolutionTime()
        );
    }

    public static List<ErrorLogViewModel> fromList(List<ErrorLog> errorLogs) {
        return errorLogs.stream()
                .map(ErrorLogViewModel::from)
                .toList();
    }
}

