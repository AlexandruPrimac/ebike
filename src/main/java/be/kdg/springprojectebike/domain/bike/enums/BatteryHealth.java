package be.kdg.springprojectebike.domain.bike.enums;

import lombok.Getter;

@Getter
public enum BatteryHealth {
    EXCELLENT("Excellent"),
    GOOD("Good"),
    FAIR("Fair"),
    POOR("Poor"),
    CRITICAL("Critical"),
    UNKNOWN("Unknown");

    private final String displayName;

    BatteryHealth(String name) {
        this.displayName = name;
    }
}
