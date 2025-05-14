package be.kdg.springprojectebike.processor;

import be.kdg.springprojectebike.domain.report.BatteryTestMax;
import be.kdg.springprojectebike.domain.report.base.TestBase;
import be.kdg.springprojectebike.domain.report.enums.TestTypes;
import be.kdg.springprojectebike.domain.test.DataFrame;
import be.kdg.springprojectebike.domain.test.DataPoint;
import be.kdg.springprojectebike.domain.test.enums.Unit;
import be.kdg.springprojectebike.repository.report.BatteryTestMaxRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Component
@AllArgsConstructor
public class BatteryTestProcessor {

    private final BatteryTestMaxRepository batteryTestMaxRepository;

    public BatteryTestMax process(List<DataFrame> dataFrames) {
        List<DataPoint> allPoints = dataFrames.stream()
                .flatMap(df -> df.getDataPoints().stream())
                .collect(Collectors.toList());

        double availableCapacity = calculateAvailableCapacity(allPoints);
        double batteryHealth = calculateBatteryHealth(availableCapacity, 500);
        int score = calculateScore(batteryHealth);

        // Create TestBase for available capacity
        TestBase capacityBase = new TestBase();
        capacityBase.setTest(TestTypes.AVAILABLE_CAPACITY);
        capacityBase.setResult(availableCapacity);
        capacityBase.setUnit(Unit.WATT);

        // Create TestBase for battery health
        TestBase batteryHealthBase = new TestBase();
        batteryHealthBase.setTest(TestTypes.BATTERY_HEALTH);
        batteryHealthBase.setResult(batteryHealth);
        batteryHealthBase.setUnit(Unit.PERCENTAGE);

        BatteryTestMax batteryTestMax = new BatteryTestMax();
        batteryTestMax.setAvailableCapacity(capacityBase);
        batteryTestMax.setBatteryHealth(batteryHealthBase);
        batteryTestMax.setScore(score);

        batteryTestMaxRepository.save(batteryTestMax);

        return batteryTestMax;
    }


    private double calculateAvailableCapacity(List<DataPoint> points) {
        return points.stream()
                .filter(p -> p.getName().equals("batteryCapacity"))
                .mapToDouble(DataPoint::getValue)
                .max()
                .orElse(0.0);
    }

    private double calculateBatteryHealth(double capacity, double nominalCapacity) {
        return (capacity / nominalCapacity) * 100.0;
    }

    private int calculateScore(double batteryHealth) {
        return (int) Math.round(batteryHealth);
    }
}
