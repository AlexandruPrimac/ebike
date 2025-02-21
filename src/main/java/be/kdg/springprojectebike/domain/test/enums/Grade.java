package be.kdg.springprojectebike.domain.test.enums;

import lombok.Getter;

@Getter
public enum Grade {
    EXCELLENT("Excellent"),
    VERY_GOOD("Very Good"),
    GOOD("Good"),
    AVERAGE("Average"),
    BELOW_AVERAGE("Below Average"),
    POOR("Poor");

    private final String displayName;

    Grade(String displayName) {
        this.displayName = displayName;
    }
}

