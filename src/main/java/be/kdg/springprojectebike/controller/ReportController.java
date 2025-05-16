package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.*;
import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.report.Report;
import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.report.ReportService;
import be.kdg.springprojectebike.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.UUID;

@Slf4j
@RequestMapping("/reports")
@Controller
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/{id}")
    public ModelAndView showTest(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("report/report");

        //TEMP
        reportService.generateBatteryTestMax(id);
        reportService.generateNominalLoadTest(id);
        reportService.generateBearingTest(id);
        reportService.generateResultOverview(id);
        reportService.generateTotalScore(id);

        Report report = reportService.getTestById(id);
        Test test = report.getTestPlannedTest().getTest();

        CustomerBike customerBike = report.getTestPlannedTest().getTest().getCustomerBike();
        modelAndView.addObject("customerBike", CustomerBikeViewModel.from(customerBike));
        modelAndView.addObject("bikeModel", BikeViewModel.from(customerBike.getBike()));
        modelAndView.addObject("battery", BatteryViewModel.from(customerBike.getBattery()));
        modelAndView.addObject("motor", MotorViewModel.from(customerBike.getBike().getMotor()));
        modelAndView.addObject("gearSystem", GearSystemViewModel.from(customerBike.getBike().getGearSystem()));
        modelAndView.addObject("reportHeader", ReportHeaderViewModel.from(test.getLocation().getWorkshopName(), test.getCreatedAt(), report.getScore()));
        modelAndView.addObject("batteryTestMax", BatteryTestMaxViewModel.from(report.getBatteryTestMax()));
        modelAndView.addObject("nominalLoadTest", NominalLoadTestViewModel.from(report.getNominalLoadTest()));
        modelAndView.addObject("bearingTest", BearingTestViewModel.from(report.getBearingTest()));
        modelAndView.addObject("resultOverview", ResultOverviewViewModel.from(report.getResultOverview()));
        modelAndView.addObject("visualInspections", VisualInspectionTestViewModel.fromList(reportService.getVisualInspection(id)));
        modelAndView.addObject("functionalOperations", FunctionalOperationTestViewModel.fromList(reportService.getFunctionalOperation(id)));

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }
}
