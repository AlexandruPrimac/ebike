package be.kdg.springprojectebike.domain.test.enums;

import lombok.Getter;

@Getter
public enum TestStatus {
    NOT_ASSIGNED("Not Assigned"),
    NOT_STARTED("Not Started"),
    PRE_TEST("Pre-Test"),
    TESTING("Testing"),
    COMPLETED("Completed");

    private final String displayName;

    TestStatus(String displayName) {
        this.displayName = displayName;
    }
}
