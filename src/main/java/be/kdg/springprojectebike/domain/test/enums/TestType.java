package be.kdg.springprojectebike.domain.test.enums;

import lombok.Getter;

@Getter
public enum TestType {

    FULL_POWER("Full Power"),
    BATTERY_CAPACITY("Battery Capacity"),
    TIRE_QUALITY("Tire Quality"),
    BRAKE("Brake"),
    LIGHTING("Lighting"),
    VIBRATION("Vibration");

    private final String displayName;

    TestType(String name) {
        this.displayName = name;
    }

}
