package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.test.PlannedTest;
import be.kdg.springprojectebike.domain.test.enums.TestDuration;

import java.util.List;
import java.util.UUID;

public record PlannedTestViewModel(
        UUID uuid,
        String testName,
        TestDuration testDuration
) {
    public static PlannedTestViewModel from(PlannedTest plannedTest) {
        if (plannedTest == null) {
            return null;
        }
        return new PlannedTestViewModel(
                plannedTest.getUuid(),
                plannedTest.getTestName(),
                plannedTest.getTestDuration()
        );
    }

    public static List<PlannedTestViewModel> fromList(List<PlannedTest> plannedTests) {
        return plannedTests.stream()
                .map(PlannedTestViewModel::from)
                .toList();
    }
}