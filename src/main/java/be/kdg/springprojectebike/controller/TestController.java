package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.*;
import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.enums.TestStatus;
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
import org.springframework.web.servlet.ModelAndView;

import java.util.UUID;

@Controller
public class TestController {

    private final static Logger LOGGER = LoggerFactory.getLogger(TestController.class);

    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/tests/{id}")
    public ModelAndView getTestDetails(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("tests/test-details");

        Test test = testService.getTestById(id);
        modelAndView.addObject("test", TestViewModel.from(test));
        modelAndView.addObject("technician", TechnicianViewModel.from(test.getTechnician()));
        modelAndView.addObject("customerBike", CustomerBikeViewModel.from(test.getCustomerBike()));
        modelAndView.addObject("bike", BikeViewModel.from(test.getCustomerBike().getBike()));
        modelAndView.addObject("motor", MotorViewModel.from(test.getCustomerBike().getBike().getMotor()));
        modelAndView.addObject("gearSystem", GearSystemViewModel.from(test.getCustomerBike().getBike().getGearSystem()));
        modelAndView.addObject("battery", BatteryViewModel.from(test.getCustomerBike().getBattery()));
        modelAndView.addObject("location", LocationViewModel.from(test.getLocation()));
        modelAndView.addObject("score", ScoreViewModel.from(test.getScore()));
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }
}