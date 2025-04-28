package be.kdg.springprojectebike.service.errorlog;

import be.kdg.springprojectebike.domain.errorlog.ErrorLog;
import be.kdg.springprojectebike.repository.errorlog.ErrorLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ErrorLogService {

    private final ErrorLogRepository errorLogRepository;

    public ErrorLogService(ErrorLogRepository errorLogRepository) {
        this.errorLogRepository = errorLogRepository;
    }

    public List<ErrorLog> getAllErrorLogs() {
        return errorLogRepository.findAll();
    }

    public ErrorLog getErrorLog(Long id) {
        return errorLogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ErrorLog with id " + id + " not found"));
    }

    public List<ErrorLog> filterBySeverity(String severity) {
        return errorLogRepository.findBySeverity(severity);
    }

    public List<ErrorLog> filterByTestBenchId(String testBenchId) {
        return errorLogRepository.findByTestBenchId(testBenchId);
    }

    public List<ErrorLog> filterByDateRange(LocalDateTime start, LocalDateTime end) {
        return errorLogRepository.findByTimestampBetween(start, end);
    }
}
