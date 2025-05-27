package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.service.errorlog.ErrorLogService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.ui.Model;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/errorlog")
@RequiredArgsConstructor
public class ErrorLogPageController {
    private final ErrorLogService errorLogService;

    @GetMapping("/{id:\\d+}")
    public String showErrorLogDetails(@PathVariable Long id, Model model, HttpServletRequest request) {
        model.addAttribute("error", errorLogService.getById(id));
        return "errorlog/details";
    }

    @PostMapping("/{id}/resolve")
    public String markAsResolved(@PathVariable Long id) {
        errorLogService.markAsResolved(id);
        return "redirect:/errorlog/" + id;
    }
}