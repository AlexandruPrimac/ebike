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

        try {
            errorLogService.logException(ex);
        } catch (Exception loggingEx) {
            System.err.println("Failed to log error to DB:");
            loggingEx.printStackTrace();
        }

        return "Unexpected error occurred. Logged for review.";
    }
}