package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.AdminViewModel;
import be.kdg.springprojectebike.domain.errorlog.ErrorLog;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.errorlog.ErrorLogService;
import be.kdg.springprojectebike.util.SecurityUtils;
import be.kdg.springprojectebike.webapi.dto.response.ErrorLogDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/errorlog")
public class ErrorLogController {

    private final ErrorLogService errorLogService;

    @GetMapping("/list")
    public String list(Model model) {
        List<ErrorLogDto> errorLogs = errorLogService.getAll();
        model.addAttribute("errors", errorLogs);
        return "errorlog/list";
    }
}
