package be.kdg.springprojectebike.processor;

import be.kdg.springprojectebike.domain.report.BearingTest;
import be.kdg.springprojectebike.domain.report.base.Bearing;
import be.kdg.springprojectebike.domain.report.enums.BearingEnum;
import be.kdg.springprojectebike.domain.report.enums.ResultStatus;
import be.kdg.springprojectebike.domain.test.DataFrame;
import be.kdg.springprojectebike.domain.test.DataPoint;
import be.kdg.springprojectebike.repository.report.BearingTestRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

import static be.kdg.springprojectebike.processor.ProcessUtility.calculateStatsBySearch;

@Slf4j
@Component
@AllArgsConstructor
public class BearingTestProcess {

    private final BearingTestRepository bearingTestRepository;

    public BearingTest process(List<DataFrame> dataFrames) {
        List<DataPoint> allPoints = dataFrames.stream()
                .flatMap(df -> df.getDataPoints().stream())
                .collect(Collectors.toList());

        return getBearingResult(allPoints);
    }

    private BearingTest getBearingResult(List<DataPoint> dataPoints) {

        //Temp
        double horizontalMin = 49.5;
        double horizontalMax = 50.5;

        double verticalMin = -1.0;
        double verticalMax = 1.0;

        // Thresholds for deviation: VERY_GOOD, GOOD, NEUTRAL, POOR, VERY_POOR
        double[] thresholds = {0.3, 0.6, 1.2, 2.0};

        double averageHorizontal = calculateStatsBySearch(dataPoints, "horizontalInclination").getAverage();
        double averageVertical = calculateStatsBySearch(dataPoints, "verticalInclination").getAverage();

        ResultStatus horizontalScore = scoreInclination(averageHorizontal, horizontalMin, horizontalMax, thresholds);
        ResultStatus verticalScore = scoreInclination(averageVertical, verticalMin, verticalMax, thresholds);

        Bearing axles = new Bearing();
        axles.setPart(BearingEnum.AXLES);
        axles.setStatus(verticalScore);

        Bearing motor = new Bearing();
        motor.setPart(BearingEnum.CRANK_MOTOR);
        motor.setStatus(horizontalScore);

        BearingTest bearingTest = new BearingTest();
        bearingTest.setAxles(axles);
        bearingTest.setMotor(motor);
        bearingTest.setScore(85);
        bearingTestRepository.save(bearingTest);

        return bearingTest;
    }

    private ResultStatus scoreInclination(double value, double minBaseline, double maxBaseline, double[] thresholds) {
        double center = (minBaseline + maxBaseline) / 2.0;
        double deviation = Math.abs(value - center);

        if (deviation <= thresholds[0]) {
            return ResultStatus.VERY_GOOD;
        } else if (deviation <= thresholds[1]) {
            return ResultStatus.GOOD;
        } else if (deviation <= thresholds[2]) {
            return ResultStatus.NEUTRAL;
        } else if (deviation <= thresholds[3]) {
            return ResultStatus.POOR;
        } else {
            return ResultStatus.VERY_POOR;
        }
    }
}
