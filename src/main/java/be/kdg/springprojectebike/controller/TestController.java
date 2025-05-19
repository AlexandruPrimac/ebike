package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.*;
import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.test.TestService;
import be.kdg.springprojectebike.service.user.TechnicianService;
import be.kdg.springprojectebike.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@RequestMapping("/tests")
@Controller
@RequiredArgsConstructor
public class TestController {

    private final TestService testService;
    private final TechnicianService technicianService;

    @ModelAttribute("metricsAll")
    public List<String> metricsAll() {
        return List.of("batteryVoltage", "batteryCurrent", "motorPower", "speed");
    }

    @GetMapping("/{id}/report")
    public ModelAndView getTestDetails(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("tests/test-report");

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


    @GetMapping
    public ModelAndView technicianTests(@AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("tests/test-all");

        modelAndView.addObject("tests", TestViewModel.fromList(testService.findAllTests()));

        modelAndView.addObject("statuses", List.of(
                "Not_Started", "Pre_Test", "Testing", "Completed", "Not_Assigned", "Archived"
        ));
        modelAndView.addObject("technicians", technicianService.getAllTechnicians()); // Returns List<TechnicianViewModel>
        modelAndView.addObject("locations", testService.getAllTestLocations()); // You'll need to implement this

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    @GetMapping("/create")
    public ModelAndView showCreateTestForm(@AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("tests/test-create");

        modelAndView.addObject("technician", technicianService.findTechnicianById(userDetails.getId()));
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    @GetMapping("/{id}")
    public ModelAndView showTest(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("tests/test-details");

        Test test = testService.getTestById(id);
        modelAndView.addObject("test", TestViewModel.from(test));
        modelAndView.addObject("customerBike", CustomerBikeViewModel.from(test.getCustomerBike()));
        modelAndView.addObject("bike", BikeViewModel.from(test.getCustomerBike().getBike()));
        modelAndView.addObject("motor", MotorViewModel.from(test.getCustomerBike().getBike().getMotor()));
        modelAndView.addObject("battery", BatteryViewModel.from(test.getCustomerBike().getBattery()));
        modelAndView.addObject("testChecks", TestCheckViewModel.fromList(test.getTestChecks()));
        modelAndView.addObject("plannedTests", TestPlannedTestViewModel.fromList(test.getPlannedTests()));
        modelAndView.addObject("technician",
                Optional.ofNullable(test.getTechnician())
                        .map(TechnicianViewModel::from)
                        .orElseGet(TechnicianViewModel::empty));

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    @GetMapping("/{id}/reload")
    public ModelAndView getTestStatus(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("fragments/test/test-fragment");

        Test test = testService.getTestById(id);
        modelAndView.addObject("test", TestViewModel.from(test));
        modelAndView.addObject("customerBike", CustomerBikeViewModel.from(test.getCustomerBike()));
        modelAndView.addObject("bike", BikeViewModel.from(test.getCustomerBike().getBike()));
        modelAndView.addObject("motor", MotorViewModel.from(test.getCustomerBike().getBike().getMotor()));
        modelAndView.addObject("battery", BatteryViewModel.from(test.getCustomerBike().getBattery()));
        modelAndView.addObject("testChecks", TestCheckViewModel.fromList(test.getTestChecks()));
        modelAndView.addObject("plannedTests", TestPlannedTestViewModel.fromList(test.getPlannedTests()));
        modelAndView.addObject("technician",
                Optional.ofNullable(test.getTechnician())
                        .map(TechnicianViewModel::from)
                        .orElseGet(TechnicianViewModel::empty));

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }
}