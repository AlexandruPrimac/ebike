package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.*;
import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.report.Report;
import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.report.ReportService;
import be.kdg.springprojectebike.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.UUID;

@Slf4j
@RequestMapping("/reports")
@Controller
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @ModelAttribute("metricsAll")
    public List<String> metricsAll() {
        return List.of("batteryVoltage", "batteryCurrent", "motorPower", "speed");
    }

    @GetMapping("/{id}")
    public ModelAndView showTest(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("report/report");

        Report report = reportService.getTestById(id);
        TestPlannedTest testPlannedTest = report.getTestPlannedTest();
        Test test = testPlannedTest.getTest();

        CustomerBike customerBike = report.getTestPlannedTest().getTest().getCustomerBike();
        modelAndView.addObject("reportUuid", report.getUuid());
        modelAndView.addObject("testPlannedTestUuid", testPlannedTest.getUuid());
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


        if (userDetails != null) {
            SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");
        }

        return modelAndView;
    }

    @GetMapping("/compare")
    public ModelAndView compareSelect(@RequestParam("base") UUID baseReportId, Model model, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("report/report-compare-select");

        List<Report> otherReports = reportService.getAllReportsExcludingDb(baseReportId);
        log.info("Found {} reports to compare against", otherReports.size());

        modelAndView.addObject("baseReportId", baseReportId);
        modelAndView.addObject("availableReports", otherReports);

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    @GetMapping("/compare/view")
    public ModelAndView compareReports(@RequestParam UUID base, @RequestParam UUID compare, @AuthenticationPrincipal CustomUserDetails userDetails) {
        ModelAndView modelAndView = new ModelAndView("report/report-compare-view");

        // Get reports
        modelAndView.addObject("baseReportId", base);
        Report reportA = reportService.getTestById(base);
        Report reportB = reportService.getTestById(compare);

        // Process Report A data
        Test testA = reportA.getTestPlannedTest().getTest();
        CustomerBike customerBikeA = testA.getCustomerBike();

        modelAndView.addObject("reportA", reportA);
        modelAndView.addObject("customerBikeA", CustomerBikeViewModel.from(customerBikeA));
        modelAndView.addObject("bikeModelA", BikeViewModel.from(customerBikeA.getBike()));
        modelAndView.addObject("batteryA", BatteryViewModel.from(customerBikeA.getBattery()));
        modelAndView.addObject("motorA", MotorViewModel.from(customerBikeA.getBike().getMotor()));
        modelAndView.addObject("gearSystemA", GearSystemViewModel.from(customerBikeA.getBike().getGearSystem()));
        modelAndView.addObject("reportHeaderA", ReportHeaderViewModel.from(testA.getLocation().getWorkshopName(), testA.getCreatedAt(), reportA.getScore()));
        modelAndView.addObject("batteryTestMaxA", BatteryTestMaxViewModel.from(reportA.getBatteryTestMax()));
        modelAndView.addObject("nominalLoadTestA", NominalLoadTestViewModel.from(reportA.getNominalLoadTest()));
        modelAndView.addObject("bearingTestA", BearingTestViewModel.from(reportA.getBearingTest()));
        modelAndView.addObject("resultOverviewA", ResultOverviewViewModel.from(reportA.getResultOverview()));
        modelAndView.addObject("visualInspectionsA", VisualInspectionTestViewModel.fromList(reportService.getVisualInspection(base)));
        modelAndView.addObject("functionalOperationsA", FunctionalOperationTestViewModel.fromList(reportService.getFunctionalOperation(base)));

        // Process Report B data
        Test testB = reportB.getTestPlannedTest().getTest();
        CustomerBike customerBikeB = testB.getCustomerBike();

        modelAndView.addObject("reportB", reportB);
        modelAndView.addObject("customerBikeB", CustomerBikeViewModel.from(customerBikeB));
        modelAndView.addObject("bikeModelB", BikeViewModel.from(customerBikeB.getBike()));
        modelAndView.addObject("batteryB", BatteryViewModel.from(customerBikeB.getBattery()));
        modelAndView.addObject("motorB", MotorViewModel.from(customerBikeB.getBike().getMotor()));
        modelAndView.addObject("gearSystemB", GearSystemViewModel.from(customerBikeB.getBike().getGearSystem()));
        modelAndView.addObject("reportHeaderB", ReportHeaderViewModel.from(testB.getLocation().getWorkshopName(), testB.getCreatedAt(), reportB.getScore()));
        modelAndView.addObject("batteryTestMaxB", BatteryTestMaxViewModel.from(reportB.getBatteryTestMax()));
        modelAndView.addObject("nominalLoadTestB", NominalLoadTestViewModel.from(reportB.getNominalLoadTest()));
        modelAndView.addObject("bearingTestB", BearingTestViewModel.from(reportB.getBearingTest()));
        modelAndView.addObject("resultOverviewB", ResultOverviewViewModel.from(reportB.getResultOverview()));
        modelAndView.addObject("visualInspectionsB", VisualInspectionTestViewModel.fromList(reportService.getVisualInspection(compare)));
        modelAndView.addObject("functionalOperationsB", FunctionalOperationTestViewModel.fromList(reportService.getFunctionalOperation(compare)));

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }
}
