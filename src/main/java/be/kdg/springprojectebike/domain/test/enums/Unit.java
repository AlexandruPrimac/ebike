package be.kdg.springprojectebike.domain.test.enums;

import lombok.Getter;

@Getter
public enum Unit {
    VOLT("Volt", "V"),
    AMPERE("Ampere", "A"),
    PERCENTAGE("Percentage", "%"),
    CELSIUS("Celsius", "°C"),
    NEWTON_METER("Newton meter", "Nm"),
    KM_PER_HOUR("Kilometer per hour", "km/h"),
    RPM("Revolutions per minute", "rpm"),
    WATT("Watt", "W"),
    WATT_HOUR("Watt hour", "Wh"),
    HERTZ("Hertz", "Hz"),
    NEWTON("Newton", "N"),
    DEGREE("Degree", ""),

    //NO VALUE
    UNSPECIFIED("", "");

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

