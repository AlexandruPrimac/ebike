package be.kdg.springprojectebike.domain.test.enums;

import lombok.Getter;

@Getter
public enum PlannedTestStatus {
    NOT_STARTED("Not Started"),
    TESTING("Testing"),
    RESULTS("Results"),
    COMPLETED("Completed");

    private final String displayName;

    PlannedTestStatus(String displayName) {
        this.displayName = displayName;
    }

}
