package be.kdg.springprojectebike.processor;

import be.kdg.springprojectebike.domain.report.NominalLoadTest;
import be.kdg.springprojectebike.domain.report.base.TestBase;
import be.kdg.springprojectebike.domain.report.enums.TestTypes;
import be.kdg.springprojectebike.domain.test.DataFrame;
import be.kdg.springprojectebike.domain.test.DataPoint;
import be.kdg.springprojectebike.domain.test.enums.Unit;
import be.kdg.springprojectebike.repository.report.NominalLoadTestRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

import static be.kdg.springprojectebike.processor.ProcessUtility.*;

@Slf4j
@Component
@AllArgsConstructor
public class NominalLoadTestProcessor {

    private final NominalLoadTestRepository nominalLoadTestRepository;

    public NominalLoadTest process(List<DataFrame> dataFrames) {
        List<DataPoint> allPoints = dataFrames.stream()
                .flatMap(df -> df.getDataPoints().stream())
                .collect(Collectors.toList());

        // Continuous Load
        TestBase loadBase = calculateContinuousLoad(allPoints);

        // Temperature Increase
        TestBase tempBase = calculateTemperatureIncrease(allPoints);

        NominalLoadTest nominalLoadTest = new NominalLoadTest();
        nominalLoadTest.setContinuousLoad(loadBase);
        nominalLoadTest.setTemperatureIncrease(tempBase);
        nominalLoadTest.setScore(calculateScore(loadBase.getResult(), tempBase.getResult()));

        nominalLoadTestRepository.save(nominalLoadTest);

        return nominalLoadTest;
    }

    private TestBase calculateContinuousLoad(List<DataPoint> dataPoints) {
        double averagePower = calculateStatsBySearch(dataPoints, "enginePowerWatt").getAverage();

        TestBase loadBase = new TestBase();
        loadBase.setTest(TestTypes.CONTINUOUS_LOAD);
        loadBase.setResult(averagePower);
        loadBase.setUnit(Unit.WATT);

        return loadBase;
    }


    private TestBase calculateTemperatureIncrease(List<DataPoint> points) {
        DoubleSummaryStatistics temp = calculateStatsBySearch(points, "batteryTemperatureCelsius");
        double temperatureIncrease = temp.getMax() - temp.getMin();

        TestBase tempBase = new TestBase();
        tempBase.setTest(TestTypes.TEMPERATURE_INCREASE);
        tempBase.setResult(temperatureIncrease);
        tempBase.setUnit(Unit.CELSIUS);

        return tempBase;
    }

    private int calculateScore(double continuousLoad, double tempIncrease) {
        //Random Temp Formula (As it's not needed)
        double loadScore = Math.min(continuousLoad / 250.0, 1.0);
        double tempPenalty = Math.min(tempIncrease / 20.0, 1.0);

        double score = (loadScore * 0.7 + (1 - tempPenalty) * 0.3) * 100;
        return (int) Math.round(score);
    }

}
