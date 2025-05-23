package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.test.FunctionalOperationTest;
import be.kdg.springprojectebike.domain.test.enums.FunctionStatus;

import java.util.List;
import java.util.UUID;

public record FunctionalOperationTestViewModel(
        UUID uuid,
        String name,
        String status
) {

    public static FunctionalOperationTestViewModel from(FunctionalOperationTest functionalOperationTest) {
        if (functionalOperationTest == null) {
            return null;
        }
        return new FunctionalOperationTestViewModel(
                functionalOperationTest.getUuid(),
                functionalOperationTest.getFunctionalOperation() != null ?
                        functionalOperationTest.getFunctionalOperation().getName() : null,
                functionalOperationTest.getStatus() != null ?
                        functionalOperationTest.getStatus().getDisplayName() : null
        );
    }

    public static List<FunctionalOperationTestViewModel> fromList(List<FunctionalOperationTest> functionalOperationTests) {
        return functionalOperationTests.stream()
                .map(FunctionalOperationTestViewModel::from)
                .toList();
    }
}
