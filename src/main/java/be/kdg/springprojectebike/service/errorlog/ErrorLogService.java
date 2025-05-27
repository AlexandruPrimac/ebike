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
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ErrorLogService {

    private final ErrorLogRepository errorRepo;
    private final ErrorCategoryRepository categoryRepo;
    private final ErrorLogMapper errorLogMapper;

//    @Transactional(readOnly = true)
//    public List<ErrorLogDto> getAll() {
//        return errorRepo.findAllProjected();
//    }

    @Transactional
    public List<ErrorLog> getAll(){
        return errorRepo.findAllWithCategory();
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

    public void logException(Exception ex, String testBenchId) {
        ErrorCategory category = categoryRepo.findByNameIgnoreCase("Unhandled Exception")
                .orElseGet(() -> {
                    ErrorCategory newCategory = new ErrorCategory();
                    newCategory.setName("Unhandled Exception");
                    return categoryRepo.save(newCategory);
                });

        ErrorLog errorLog = new ErrorLog();
        errorLog.setCategory(category);
        errorLog.setErrorCode("EX-" + ex.getClass().getSimpleName());
        //If Error log = NoResourceFoundException Not Cirital
        errorLog.setSeverity(getSeverity(errorLog.getErrorCode()));
        errorLog.setDescription(getStackTrace(ex));
        errorLog.setTimestamp(LocalDateTime.now());
        errorLog.setTestBenchId(testBenchId);
        errorLog.setResolved(false);

        errorRepo.save(errorLog);
        //log.error("Logged exception: {}", ex.getMessage(), ex);
    }

    private String getStackTrace(Exception ex) {
        StringWriter sw = new StringWriter();
        ex.printStackTrace(new PrintWriter(sw));
        return sw.toString();
    }

    private Severity getSeverity(String severity) {
        //Logic here
        if(severity.contains("NoResourceFoundException")) {
            return Severity.MINIMAL;
        } else{
            return Severity.CRITICAL;
        }
    }
}