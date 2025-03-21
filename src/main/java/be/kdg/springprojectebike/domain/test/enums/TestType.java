package be.kdg.springprojectebike.domain.test.enums;

import lombok.Getter;

@Getter
public enum TestType {
    FULL_POWER("full_power"),
    BATTERY_CAPACITY("battery_capacity"),
    TIRE_QUALITY("tire_quality"),
    BRAKE("Brake"),
    LIGHTING("Lighting"),
    VIBRATION("Vibration");

    private final String displayName;

    TestType(String displayName) {this.displayName = displayName;}
}
