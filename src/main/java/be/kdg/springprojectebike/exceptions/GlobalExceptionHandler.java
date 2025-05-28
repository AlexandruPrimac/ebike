package be.kdg.springprojectebike.exceptions;

import be.kdg.springprojectebike.service.errorlog.ErrorLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {
    private final ErrorLogService errorLogService;

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ResponseBody
    public String handleGeneric(Exception ex) {
        // Log to console or application logs
        System.err.println("Unhandled exception caught:");
        ex.printStackTrace(); // Optional: log.error("Unhandled exception", ex);

        try {
            errorLogService.logException(ex);
        } catch (Exception loggingEx) {
            // If logging to DB fails, log that too!
            System.err.println("Failed to log error to DB:");
            loggingEx.printStackTrace();
        }

        return "Unexpected error occurred. Logged for review.";
    }
}