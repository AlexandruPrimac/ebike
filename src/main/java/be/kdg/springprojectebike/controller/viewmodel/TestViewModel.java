package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.enums.TestStatus;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record TestViewModel(
        UUID uuid,
        String qrCodeFilePath,
        TestStatus testStatus,
        UUID customerBikeId,
        UUID technicianId,
        UUID scoreId,
        UUID locationId,
        Instant createdAt,
        Instant updatedAt
) {
    public static TestViewModel from(Test test) {
        return new TestViewModel(
                test.getUuid(),
                test.getQrCodeFilePath(),
                test.getTestStatus(),
                test.getCustomerBike() != null ? test.getCustomerBike().getUuid() : null,
                test.getTechnician() != null ? test.getTechnician().getUuid() : null,
                test.getScore() != null ? test.getScore().getUuid() : null,
                test.getLocation() != null ? test.getLocation().getUuid() : null,
                test.getCreatedAt(),
                test.getUpdatedAt()
        );
    }

    public static List<TestViewModel> fromList(List<Test> tests) {
        return tests.stream()
                .map(TestViewModel::from)
                .toList();
    }
}