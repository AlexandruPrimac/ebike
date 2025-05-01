package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import be.kdg.springprojectebike.domain.test.enums.PlannedTestStatus;
import be.kdg.springprojectebike.domain.test.enums.TestDuration;

import java.util.List;
import java.util.UUID;

public record TestPlannedTestViewModel(
        UUID uuid,
        UUID testId,
        UUID plannedTestId,
        UUID apiTestId,
        String testName,
        TestDuration testDuration,
        PlannedTestStatus testStatus
) {
    public static TestPlannedTestViewModel from(TestPlannedTest testPlannedTest) {
        if (testPlannedTest == null) {
            return null;
        }
        return new TestPlannedTestViewModel(
                testPlannedTest.getUuid(),
                testPlannedTest.getTest() != null ? testPlannedTest.getTest().getUuid() : null,
                testPlannedTest.getPlannedTest() != null ? testPlannedTest.getPlannedTest().getUuid() : null,
                testPlannedTest.getApiTestUuid() != null ? testPlannedTest.getApiTestUuid() : null,
                testPlannedTest.getPlannedTest() != null ? testPlannedTest.getPlannedTest().getTestName() : null,
                testPlannedTest.getPlannedTest() != null ? testPlannedTest.getPlannedTest().getTestDuration() : null,
                testPlannedTest.getStatus()
        );
    }

    public static List<TestPlannedTestViewModel> fromList(List<TestPlannedTest> testPlannedTests) {
        return testPlannedTests.stream()
                .map(TestPlannedTestViewModel::from)
                .toList();
    }
}