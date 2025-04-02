package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.test.TestCheck;

import java.util.List;
import java.util.UUID;

public record TestCheckViewModel(
        UUID uuid,
        Boolean done,
        UUID testId,
        UUID checkId,
        String checkName,
        String notes
) {
    public static TestCheckViewModel from(TestCheck testCheck) {
        if (testCheck == null) {
            return null;
        }
        return new TestCheckViewModel(
                testCheck.getUuid(),
                testCheck.getIsDone(),
                testCheck.getTest() != null ? testCheck.getTest().getUuid() : null,
                testCheck.getCheck() != null ? testCheck.getCheck().getUuid() : null,
                testCheck.getCheck() != null ? testCheck.getCheck().getName() : null,
                testCheck.getNotes()
        );
    }

    public static List<TestCheckViewModel> fromList(List<TestCheck> testChecks) {
        return testChecks.stream()
                .map(TestCheckViewModel::from)
                .toList();
    }
}