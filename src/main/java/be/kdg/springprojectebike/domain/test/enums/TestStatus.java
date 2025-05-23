package be.kdg.springprojectebike.domain.test.enums;

import be.kdg.springprojectebike.domain.test.Test;
import lombok.Getter;

@Getter
public enum TestStatus {
    NOT_ASSIGNED("Not Assigned"),
    NOT_STARTED("Not Started"),
    PRE_TEST("Pre-Test"),
    TESTING("Testing"),
    COMPLETED("Completed"),
    ARCHIVED("Archived");

    private final String displayName;

    TestStatus(String displayName) {
        this.displayName = displayName;
    }

    public static boolean canStartTest(Test currentTest) {
        return currentTest.getTestStatus() == NOT_ASSIGNED
                && currentTest.getTechnician() != null;
    }
}
