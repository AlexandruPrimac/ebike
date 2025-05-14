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

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Component
@AllArgsConstructor
public class NominalLoadTestProcessor {

    private final NominalLoadTestRepository nominalLoadTestRepository;

    public NominalLoadTest process(List<DataFrame> dataFrames) {
        List<DataPoint> allPoints = dataFrames.stream()
                .flatMap(df -> df.getDataPoints().stream())
                .collect(Collectors.toList());

        double continuousLoad = calculateContinuousLoad(allPoints);
        double temperatureIncrease = calculateTemperatureIncrease(allPoints);
        int score = calculateScore(continuousLoad, temperatureIncrease);

        // Continuous Load
        TestBase loadBase = new TestBase();
        loadBase.setTest(TestTypes.CONTINUOUS_LOAD);
        loadBase.setResult(continuousLoad);
        loadBase.setUnit(Unit.WATT);

        // Temperature Increase
        TestBase tempBase = new TestBase();
        tempBase.setTest(TestTypes.TEMPERATURE_INCREASE);
        tempBase.setResult(temperatureIncrease);
        tempBase.setUnit(Unit.CELSIUS);

        NominalLoadTest nominalLoadTest = new NominalLoadTest();
        nominalLoadTest.setContinuousLoad(loadBase);
        nominalLoadTest.setTemperatureIncrease(tempBase);
        nominalLoadTest.setScore(score);

        nominalLoadTestRepository.save(nominalLoadTest);

        return nominalLoadTest;
    }

    private double calculateContinuousLoad(List<DataPoint> points) {
        Map<String, List<DataPoint>> grouped = points.stream()
                .filter(p -> p.getName().equals("batteryVoltage") || p.getName().equals("batteryCurrent"))
                .collect(Collectors.groupingBy(DataPoint::getName));

        List<DataPoint> voltagePoints = grouped.getOrDefault("batteryVoltage", List.of());
        List<DataPoint> currentPoints = grouped.getOrDefault("batteryCurrent", List.of());

        int minSize = Math.min(voltagePoints.size(), currentPoints.size());
        if (minSize == 0) return 0.0;

        double totalPower = 0.0;
        for (int i = 0; i < minSize; i++) {
            double voltage = voltagePoints.get(i).getValue();
            double current = currentPoints.get(i).getValue();
            totalPower += voltage * current;
        }

        return totalPower / minSize;
    }

    private double calculateTemperatureIncrease(List<DataPoint> points) {
        List<DataPoint> tempPoints = points.stream()
                .filter(p -> p.getName().equals("batteryTemperatureCelsius"))
                .collect(Collectors.toList());

        if (tempPoints.isEmpty()) return 0.0;

        double start = tempPoints.get(0).getValue();
        double end = tempPoints.get(tempPoints.size() - 1).getValue();
        return end - start;
    }

    private int calculateScore(double continuousLoad, double tempIncrease) {
        if (continuousLoad >= 250 && tempIncrease <= 10) return 97;
        if (continuousLoad >= 200 && tempIncrease <= 15) return 85;
        return 70;
    }
}
