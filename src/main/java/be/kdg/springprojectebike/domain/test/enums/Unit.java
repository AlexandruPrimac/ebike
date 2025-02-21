package be.kdg.springprojectebike.domain.test.enums;

import lombok.Getter;

@Getter
public enum Unit {
    // Battery-related units
    VOLT("Volt", "V"),
    AMPERE("Ampere", "A"),
    PERCENTAGE("Percentage", "%"),
    CELSIUS("Celsius", "°C"),

    // Other parameters
    NEWTON_METER("Newton meter", "Nm"),
    KM_PER_HOUR("Kilometer per hour", "km/h"),
    RPM("Revolutions per minute", "rpm"),
    WATT("Watt", "W"),
    HERTZ("Hertz", "Hz"),
    NEWTON("Newton", "N"),
    DEGREE("Degree", ""),

    //NO VALUE
    NO_VALUE("No Value", "");

    private final String fullName;
    private final String symbol;

    Unit(String fullName, String symbol) {
        this.fullName = fullName;
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return fullName + " " + symbol;
    }
}

