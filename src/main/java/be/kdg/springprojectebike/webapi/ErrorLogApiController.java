package be.kdg.springprojectebike.webapi;


import be.kdg.springprojectebike.domain.errorlog.ErrorLog;
import be.kdg.springprojectebike.domain.errorlog.Severity;
import be.kdg.springprojectebike.service.errorlog.ErrorLogService;
import be.kdg.springprojectebike.webapi.dto.response.ErrorLogDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.ErrorLogMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/error-logs")
@RequiredArgsConstructor
public class ErrorLogApiController {

    private final ErrorLogService errorLogService;
    private final ErrorLogMapper errorLogMapper;

    @GetMapping
    public List<ErrorLogDto> getAllErrorLogs() {
        List<ErrorLog> errorLogs = errorLogService.getAll();
        return errorLogs.stream()
                .map(errorLogMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ErrorLogDto getErrorLog(@PathVariable Long id) {
        return errorLogService.getById(id);
    }

    @PostMapping("/{id}/resolve")
    public ResponseEntity<Void> resolve(@PathVariable Long id) {
        errorLogService.markAsResolved(id);
        return ResponseEntity.ok().build();
    }
}