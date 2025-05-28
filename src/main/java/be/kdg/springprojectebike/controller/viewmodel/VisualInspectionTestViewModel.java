package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.test.VisualInspectionTest;

import java.util.List;
import java.util.UUID;

public record VisualInspectionTestViewModel(
        UUID uuid,
        String name,
        String status
) {
    public static VisualInspectionTestViewModel from(VisualInspectionTest visualInspectionTest) {
        if (visualInspectionTest == null) {
            return null;
        }
        return new VisualInspectionTestViewModel(
                visualInspectionTest.getUuid(),
                visualInspectionTest.getVisualInspection() != null ?
                        visualInspectionTest.getVisualInspection().getName() : null,
                visualInspectionTest.getStatus() != null ?
                        visualInspectionTest.getStatus().getDisplayName() : null
        );
    }

    public static List<VisualInspectionTestViewModel> fromList(List<VisualInspectionTest> visualInspectionTests) {
        return visualInspectionTests.stream()
                .map(VisualInspectionTestViewModel::from)
                .toList();
    }
}