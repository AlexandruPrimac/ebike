package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.report.BatteryTestMax;
import be.kdg.springprojectebike.domain.report.base.TestBase;

public record BatteryTestMaxViewModel(
        Long id,
        Double availableCapacityResult,
        String availableCapacityUnit,
        Double batteryHealthResult,
        String batteryHealthUnit,
        Integer score
) {
    public static BatteryTestMaxViewModel from(BatteryTestMax batteryTestMax) {
        TestBase availableCapacity = batteryTestMax.getAvailableCapacity();
        TestBase batteryHealth = batteryTestMax.getBatteryHealth();

        return new BatteryTestMaxViewModel(
                batteryTestMax.getId(),
                availableCapacity.getResult(),
                availableCapacity.getUnit().getSymbol(),
                batteryHealth.getResult(),
                batteryHealth.getUnit().getSymbol(),
                batteryTestMax.getScore()
        );
    }
}

