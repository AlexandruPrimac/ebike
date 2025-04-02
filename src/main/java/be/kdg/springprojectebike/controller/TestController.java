package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.test.TestService;
import be.kdg.springprojectebike.service.user.TechnicianService;
import be.kdg.springprojectebike.util.SecurityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@Controller
public class TestController {

    private final static Logger LOGGER = LoggerFactory.getLogger(TestController.class);

    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/tests/{id}")
    public String getTestDetails(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        Test test = testService.getTestById(id);

        model.addAttribute("test", test);
        SecurityUtils.addUserDetailsToModel(userDetails, model, "role", "username");

        return "tests/test-details";
    }
}