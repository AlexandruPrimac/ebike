package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.domain.errorlog.ErrorLog;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.errorlog.ErrorLogService;
import be.kdg.springprojectebike.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/errorlog")
@RequiredArgsConstructor
@Slf4j
public class ErrorLogController {

    private final ErrorLogService errorLogService;

    @GetMapping("/list")
    public ModelAndView listErrorLogs(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        final ModelAndView modelAndView = new ModelAndView("errorlog/list");

        model.addAttribute("errors", errorLogService.getAllErrorLogs());

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    @GetMapping("/{id}")
    public ModelAndView showErrorLogDetails(@AuthenticationPrincipal CustomUserDetails userDetails, @PathVariable Long id, Model model) {
        final ModelAndView modelAndView = new ModelAndView("\"errorlog/details\"");

        ErrorLog errorLog = errorLogService.getErrorLog(id);
        model.addAttribute("error", errorLog);

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }
}
