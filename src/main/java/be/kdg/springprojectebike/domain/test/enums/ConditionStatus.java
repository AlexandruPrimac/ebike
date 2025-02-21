package be.kdg.springprojectebike.domain.test.enums;

import lombok.Getter;

@Getter
public enum ConditionStatus {
    VERY_POOR("Very Poor"),
    POOR("Poor"),
    NEUTRAL("Neutral"),
    GOOD("Good"),
    GOOD_AS_NEW("Good as New"),
    NOT_APPLICABLE("N/A");

    private final String displayName;

    ConditionStatus(String displayName) {
        this.displayName = displayName;
    }
}
