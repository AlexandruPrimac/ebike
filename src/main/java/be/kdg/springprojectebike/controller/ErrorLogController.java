package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.domain.errorlog.ErrorLog;
import be.kdg.springprojectebike.service.errorlog.ErrorLogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/errorlog")
public class ErrorLogController {

    private final ErrorLogService errorLogService;

    public ErrorLogController(ErrorLogService errorLogService) {
        this.errorLogService = errorLogService;
    }

    @GetMapping("/list")
    public String listErrorLogs(Model model) {
        model.addAttribute("errors", errorLogService.getAllErrorLogs());
        return "errorlog/list";
    }

    @GetMapping("/{id}")
    public String showErrorLogDetails(@PathVariable Long id, Model model) {
        ErrorLog errorLog = errorLogService.getErrorLog(id);
        model.addAttribute("error", errorLog);
        return "errorlog/details";
    }
}
