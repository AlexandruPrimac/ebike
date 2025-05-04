package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.AdminViewModel;
import be.kdg.springprojectebike.domain.errorlog.ErrorLog;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.errorlog.ErrorLogService;
import be.kdg.springprojectebike.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/errorlog")
@RequiredArgsConstructor
@Slf4j
public class ErrorLogController {

    private final ErrorLogService errorLogService;

    @GetMapping("/list")
    public String listErrorLogs(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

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
