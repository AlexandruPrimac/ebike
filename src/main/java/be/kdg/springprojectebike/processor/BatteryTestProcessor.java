package be.kdg.springprojectebike.processor;

import be.kdg.springprojectebike.domain.bike.Battery;
import be.kdg.springprojectebike.domain.bike.enums.BatteryHealth;
import be.kdg.springprojectebike.domain.report.BatteryTestMax;
import be.kdg.springprojectebike.domain.report.base.TestBase;
import be.kdg.springprojectebike.domain.report.enums.TestTypes;
import be.kdg.springprojectebike.domain.test.DataFrame;
import be.kdg.springprojectebike.domain.test.DataPoint;
import be.kdg.springprojectebike.domain.test.enums.Unit;
import be.kdg.springprojectebike.repository.bike.BatteryRepository;
import be.kdg.springprojectebike.repository.report.BatteryTestMaxRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@Component
@AllArgsConstructor
public class BatteryTestProcessor {

    private final BatteryTestMaxRepository batteryTestMaxRepository;
    private final BatteryRepository batteryRepository;

    public BatteryTestMax process(List<DataFrame> dataFrames, Battery battery) {
        List<DataPoint> allPoints = dataFrames.stream()
                .flatMap(df -> df.getDataPoints().stream())
                .collect(Collectors.toList());

        double averageCurrent = calculateAverageBySearch(allPoints, "batteryCurrent");
        double averageVoltage = calculateAverageBySearch(allPoints, "batteryVoltage");
        double averageBatteryCapacity = calculateAverageBySearch(allPoints, "batteryCapacity");

        double availableCapacity = calculateAvailableCapacity(averageCurrent, averageVoltage, averageBatteryCapacity);

        double batteryHealth = calculateBatteryHealth(availableCapacity, battery.getCapacity());
        int score = calculateScore(batteryHealth);


        // Create TestBase for available capacity
        TestBase capacityBase = new TestBase();
        capacityBase.setTest(TestTypes.AVAILABLE_CAPACITY);
        capacityBase.setResult(availableCapacity);
        capacityBase.setUnit(Unit.WATT_HOUR);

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

        //Save Battery (For Bike)
        battery.setCapacity(availableCapacity);
        battery.setHealth(batteryHealth);
        battery.setBatteryHealth(calculateEnumBatteryHealth(batteryHealth));

        batteryRepository.save(battery);

        return batteryTestMax;
    }

    private double calculateAverageBySearch(List<DataPoint> points, String search) {
        DoubleSummaryStatistics stats = points.stream()
                .filter(p -> p.getName().equals(search))
                .mapToDouble(DataPoint::getValue)
                .summaryStatistics();

        log.debug("{} stats: {}", search, stats);

        return stats.getAverage();
    }

    private double calculateAvailableCapacity(double current, double voltage, double capacity) {
        double watts = current * voltage;
        double pointCapacity = capacity / 100;
        double availableCapacity = watts * pointCapacity;

        log.debug("Watts: {}", watts);
        log.debug("pointCapacity: {}", pointCapacity);
        log.debug("Available capacity: {}", availableCapacity);

        return Math.round(availableCapacity);
    }

    private double calculateBatteryHealth(double capacity, double maxCapacity) {
        return Math.round((capacity / maxCapacity) * 100.0);
    }

    private int calculateScore(double batteryHealth) {
        return (int) Math.round(batteryHealth);
    }

    public BatteryHealth calculateEnumBatteryHealth(double batteryHealth) {
        return
                batteryHealth >= 95 ? BatteryHealth.EXCELLENT :
                batteryHealth >= 80 ? BatteryHealth.GOOD :
                batteryHealth >= 60 ? BatteryHealth.FAIR :
                batteryHealth >= 40 ? BatteryHealth.POOR :
                batteryHealth >= 1 ? BatteryHealth.CRITICAL :
                BatteryHealth.UNKNOWN;
    }
}
