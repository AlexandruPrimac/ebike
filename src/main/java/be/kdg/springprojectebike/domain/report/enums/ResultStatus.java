package be.kdg.springprojectebike.domain.report.enums;

import lombok.Getter;

@Getter
public enum ResultStatus {
    VERY_POOR("Very Poor"),
    POOR("Poor"),
    NEUTRAL("Neutral"),
    GOOD("Good"),
    VERY_GOOD("Very Good"),
    NOT_APPLICABLE("N/A");

    private final String displayName;

    ResultStatus(String displayName) {
        this.displayName = displayName;
    }
}
