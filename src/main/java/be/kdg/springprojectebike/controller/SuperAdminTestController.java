package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.*;
import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.test.TestService;
import be.kdg.springprojectebike.service.user.AdminService;
import be.kdg.springprojectebike.service.user.SuperAdminService;
import be.kdg.springprojectebike.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.UUID;
@Controller
@RequestMapping("/superadmin/tests")
@RequiredArgsConstructor
public class SuperAdminTestController {
    //Services
    private final TestService testService;
    private final SuperAdminService superAdminService;

    @GetMapping
    public ModelAndView superAdminTests(@AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("tests/test-all");

        modelAndView.addObject("tests", TestViewModel.fromList(testService.findAllTests()));

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    @GetMapping("/{id}")
    public ModelAndView showCreateTestForm(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("tests/test-superadmin");

        Test test = testService.getTestById(id);
        modelAndView.addObject("test", TestViewModel.from(test));
        modelAndView.addObject("customerBike", CustomerBikeViewModel.from(test.getCustomerBike()));
        modelAndView.addObject("bike", BikeViewModel.from(test.getCustomerBike().getBike()));
        modelAndView.addObject("testChecks", TestCheckViewModel.fromList(test.getTestChecks()));
        modelAndView.addObject("plannedTests", TestPlannedTestViewModel.fromList(test.getPlannedTests()));
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }
}
