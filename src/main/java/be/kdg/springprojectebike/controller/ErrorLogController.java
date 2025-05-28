package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.domain.errorlog.Severity;
import be.kdg.springprojectebike.service.errorlog.ErrorLogService;
import be.kdg.springprojectebike.webapi.dto.response.ErrorLogDto;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("/errorlog")
public class ErrorLogController {

    private final ErrorLogService errorLogService;

    @GetMapping("/list")
    public String listFilteredErrorLogs(
            @RequestParam(required = false) String severity,
            @RequestParam(required = false) Boolean resolved,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end,
            Model model
    ) {
        List<ErrorLogDto> logs = errorLogService.filter(severity, resolved, start, end);
        model.addAttribute("errors", logs);
        model.addAttribute("severities", Severity.values());
        model.addAttribute("resolved", resolved);
        model.addAttribute("start", start);
        model.addAttribute("end", end);

        return "errorlog/list";
    }

    @GetMapping("/{id}")
    public String showErrorLogDetails(@PathVariable Long id, Model model, HttpServletRequest request) {
        model.addAttribute("error", errorLogService.getById(id));
        return "errorlog/details";
    }

    @PostMapping("/{id}/resolve")
    public String markAsResolved(@PathVariable Long id) {
        errorLogService.markAsResolved(id);
        return "redirect:/errorlog/" + id;
    }

    @PostMapping("/resolveAll")
    public String resolveAllErrors() {
        errorLogService.markAllAsResolved();
        return "redirect:/errorlog/list";
    }
}