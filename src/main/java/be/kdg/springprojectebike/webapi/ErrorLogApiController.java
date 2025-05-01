package be.kdg.springprojectebike.webapi;


import be.kdg.springprojectebike.domain.errorlog.ErrorLog;
import be.kdg.springprojectebike.service.errorlog.ErrorLogService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/error-logs")
@RequiredArgsConstructor
@Slf4j
public class ErrorLogApiController {

    private final ErrorLogService errorLogService;

    @GetMapping
    public List<ErrorLog> getAllErrorLogs() {
        return errorLogService.getAllErrorLogs();
    }

    @GetMapping("/{id}")
    public ErrorLog getErrorLog(@PathVariable Long id) {
        return errorLogService.getErrorLog(id);
    }

    @GetMapping("/filter")
    public List<ErrorLog> filterErrorLogs(
            @RequestParam(required = false) String severity,
            @RequestParam(required = false) String testBenchId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {

        if (severity != null) {
            return errorLogService.filterBySeverity(severity);
        } else if (testBenchId != null) {
            return errorLogService.filterByTestBenchId(testBenchId);
        } else if (start != null && end != null) {
            return errorLogService.filterByDateRange(start, end);
        } else {
            return errorLogService.getAllErrorLogs();
        }
    }
}