package be.kdg.springprojectebike.service.report;

import be.kdg.springprojectebike.domain.bike.Battery;
import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.report.*;
import be.kdg.springprojectebike.domain.test.*;
import be.kdg.springprojectebike.processor.*;
import be.kdg.springprojectebike.repository.report.ReportRepository;
import be.kdg.springprojectebike.repository.test.FunctionalOperationRepository;
import be.kdg.springprojectebike.repository.test.FunctionalOperationTestRepository;
import be.kdg.springprojectebike.repository.test.TestRepository;
import be.kdg.springprojectebike.repository.test.VisualInspectionTestRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReportService {

    private final VisualInspectionTestRepository visualInspectionTestRepository;
    private final ReportRepository reportRepository;
    private final BatteryTestProcessor batteryTestProcessor;
    private final NominalLoadTestProcessor nominalLoadTestProcessor;
    private final BearingTestProcess bearingTestProcess;
    private final ResultOverviewProcessor resultOverviewProcessor;
    private final ResultScoreProcessor resultScoreProcessor;
    private final FunctionalOperationTestRepository functionalOperationTestRepository;

    public Report getTestById(UUID id) {

        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Report not found"));

        return report;
    }


    public void generateBatteryTestMax(UUID reportUuid) {
        Report report = reportRepository.findById(reportUuid)
                .orElseThrow(() -> new IllegalArgumentException("Report not found"));


        TestPlannedTest testPlannedTest = report.getTestPlannedTest();
        List<DataFrame> dataFrames = testPlannedTest.getDataFrames();

        CustomerBike customerBike = testPlannedTest.getTest().getCustomerBike();
        Battery battery = customerBike.getBattery();

        BatteryTestMax result = batteryTestProcessor.process(dataFrames, battery);

        report.setBatteryTestMax(result);
        reportRepository.save(report);
    }

    public void generateNominalLoadTest(UUID reportUuid) {
        Report report = reportRepository.findById(reportUuid)
                .orElseThrow(() -> new IllegalArgumentException("Report not found"));


        TestPlannedTest testPlannedTest = report.getTestPlannedTest();
        List<DataFrame> dataFrames = testPlannedTest.getDataFrames();

        NominalLoadTest nominalLoadTest = nominalLoadTestProcessor.process(dataFrames);
        report.setNominalLoadTest(nominalLoadTest);
        reportRepository.save(report);
    }

    public void generateBearingTest(UUID reportUuid) {
        Report report = reportRepository.findById(reportUuid)
                .orElseThrow(() -> new IllegalArgumentException("Report not found"));

        TestPlannedTest testPlannedTest = report.getTestPlannedTest();
        List<DataFrame> dataFrames = testPlannedTest.getDataFrames();

        BearingTest bearingTest = bearingTestProcess.process(dataFrames);
        report.setBearingTest(bearingTest);
        reportRepository.save(report);
    }

    public void generateResultOverview(UUID reportUuid) {
        Report report = reportRepository.findById(reportUuid)
                .orElseThrow(() -> new IllegalArgumentException("Report not found"));

        TestPlannedTest testPlannedTest = report.getTestPlannedTest();
        List<DataFrame> dataFrames = testPlannedTest.getDataFrames();

        Bike bike = testPlannedTest.getTest().getCustomerBike().getBike();

        ResultOverview resultOverview = resultOverviewProcessor.process(dataFrames, bike);
        report.setResultOverview(resultOverview);
        reportRepository.save(report);
    }

    public void generateTotalScore(UUID reportUuid) {
        Report report = reportRepository.findById(reportUuid)
                .orElseThrow(() -> new IllegalArgumentException("Report not found"));

        Score score = resultScoreProcessor.process(report.getResultOverview().getScore(), + report.getBatteryTestMax().getScore(), report.getBearingTest().getScore(), report.getNominalLoadTest().getScore());
        report.setScore(score);
        reportRepository.save(report);
    }

    public List<VisualInspectionTest> getVisualInspection(UUID reportUuid) {
        Report report = reportRepository.findById(reportUuid)
                .orElseThrow(() -> new IllegalArgumentException("Report not found"));

        UUID testUuid = report.getTestPlannedTest().getTest().getUuid();

        List<VisualInspectionTest> visualInspectionTests = visualInspectionTestRepository.findByTestUuid(testUuid);
        return visualInspectionTests;
    }

    public List<FunctionalOperationTest> getFunctionalOperation(UUID reportUuid) {
        Report report = reportRepository.findById(reportUuid)
                .orElseThrow(() -> new IllegalArgumentException("Report not found"));

        UUID testUuid = report.getTestPlannedTest().getTest().getUuid();

        List<FunctionalOperationTest> functionalOperationTests = functionalOperationTestRepository.findByTestUuid(testUuid);
        return functionalOperationTests;
    }
}
