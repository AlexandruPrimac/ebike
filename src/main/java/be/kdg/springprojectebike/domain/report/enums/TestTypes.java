package be.kdg.springprojectebike.domain.report.enums;

import lombok.Getter;

@Getter
public enum TestTypes {
    CONTINUOUS_LOAD("Continuous Load"),
    TEMPERATURE_INCREASE("Temperature Increase"),
    AVAILABLE_CAPACITY("Available Capacity"),
    BATTERY_HEALTH("Battery Health"),
    MOTOR_POWER_MAX("Motor Power (Max)"),
    MOTOR_TORQUE_MAX("Motor Torque (Max)"),
    MAX_SUPPORT("Maximum Support"),
    WHEEL_POWER_MAX("Wheel Power (Max)");

    private final String displayName;

    TestTypes(String displayName) {
        this.displayName = displayName;
    }
}
