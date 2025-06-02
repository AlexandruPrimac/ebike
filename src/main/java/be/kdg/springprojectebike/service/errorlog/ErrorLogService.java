package be.kdg.springprojectebike.service.errorlog;

import be.kdg.springprojectebike.domain.errorlog.ErrorCategory;
import be.kdg.springprojectebike.domain.errorlog.ErrorLog;
import be.kdg.springprojectebike.domain.errorlog.Severity;
import be.kdg.springprojectebike.exceptions.NotFoundException;
import be.kdg.springprojectebike.repository.errorlog.ErrorCategoryRepository;
import be.kdg.springprojectebike.repository.errorlog.ErrorLogRepository;
import be.kdg.springprojectebike.webapi.dto.response.ErrorLogDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.ErrorLogMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ErrorLogService {

    private final ErrorLogRepository errorRepo;
    private final ErrorCategoryRepository categoryRepo;
    private final ErrorLogRepository errorLogRepository;
    private final ErrorLogMapper errorLogMapper;

    public List<ErrorLog> getFullEntities() {
        return errorRepo.findAllWithCategory();
    }

    public List<ErrorLogDto> getAll() {
        List<ErrorLogDto> list = errorRepo.findAllProjected();
        return list.stream()
                .map(dto -> new ErrorLogDto(
                        dto.id(),
                        dto.category(),
                        dto.severity(),
                        dto.errorCode(),
                        dto.timestamp(),
                        dto.resolved(),
                        dto.resolutionTime()
                ))
                .toList();
    }

    @Transactional(readOnly = true)
    public ErrorLogDto getById(Long id) {
        return errorRepo.findProjectedById(id)
                .orElseThrow(() -> new NotFoundException("ErrorLog with ID " + id + " not found"));
    }

    @Transactional
    public void markAsResolved(Long id) {
        ErrorLog error = errorRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("ErrorLog with ID " + id + " not found"));
        error.setResolved(true);
        error.setResolutionTime(LocalDateTime.now());
        errorRepo.save(error);
    }

    @Transactional
    public void markAllAsResolved() {
        errorLogRepository.resolveAll();
    }

    public void logException(Exception ex) {
        try {
            ErrorCategory category = categoryRepo.findByNameIgnoreCase("Unhandled Exception")
                    .orElseGet(() -> {
                        ErrorCategory newCategory = new ErrorCategory();
                        newCategory.setName("Unhandled Exception");
                        return categoryRepo.save(newCategory);
                    });

            ErrorLog errorLog = new ErrorLog();
            errorLog.setCategory(category);
            errorLog.setErrorCode("EX-" + ex.getClass().getSimpleName());
            errorLog.setSeverity(getSeverity(errorLog.getErrorCode()));
            errorLog.setDescription(getStackTrace(ex));
            errorLog.setTimestamp(LocalDateTime.now());
            errorLog.setResolved(false);

            errorRepo.save(errorLog);
        } catch (Exception e) {
            System.err.println("Failed to log exception: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private String getStackTrace(Exception ex) {
        StringWriter sw = new StringWriter();
        ex.printStackTrace(new PrintWriter(sw));
        return sw.toString();
    }

    private Severity getSeverity(String exceptionName) {
        if (exceptionName == null || exceptionName.isBlank()) {
            return Severity.INFO;
        }

        exceptionName = exceptionName.toLowerCase();

        if (exceptionName.contains("noresourcefound") || exceptionName.contains("notfound")) {
            return Severity.MINIMAL;
        } else if (exceptionName.contains("illegalargument") || exceptionName.contains("invalid")) {
            return Severity.WARNING;
        } else if (exceptionName.contains("nullpointer") || exceptionName.contains("system") || exceptionName.contains("jpa")) {
            return Severity.CRITICAL;
        } else {
            return Severity.INFO;
        }
    }

    @Transactional(readOnly = true)
    public List<ErrorLogDto> filter(String severity, Boolean resolved, LocalDateTime start, LocalDateTime end) {
        return errorRepo.findAllProjected().stream()
                .filter(error -> severity == null || severity.isBlank() || error.severity().name().equalsIgnoreCase(severity))
                .filter(error -> resolved == null || error.resolved() == resolved)
                .filter(error -> start == null || !error.timestamp().isBefore(start))
                .filter(error -> end == null || !error.timestamp().isAfter(end))
                .sorted(Comparator.comparing(ErrorLogDto::timestamp).reversed()) // 🔥 Add this line
                .toList();
    }
}