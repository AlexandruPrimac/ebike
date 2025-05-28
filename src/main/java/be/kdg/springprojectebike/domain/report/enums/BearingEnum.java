package be.kdg.springprojectebike.domain.report.enums;

import lombok.Getter;

@Getter
public enum BearingEnum {
    AXLES("Front / Rear Axles"),
    CRANK_MOTOR("Crank / Motor");

    private final String displayName;

    BearingEnum(String displayName) {
        this.displayName = displayName;
    }
}
