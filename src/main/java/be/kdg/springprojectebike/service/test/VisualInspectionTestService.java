package be.kdg.springprojectebike.service.test;

import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import be.kdg.springprojectebike.domain.test.VisualInspectionTest;
import be.kdg.springprojectebike.domain.test.enums.ConditionStatus;
import be.kdg.springprojectebike.repository.test.TestPlannedTestRepository;
import be.kdg.springprojectebike.repository.test.VisualInspectionTestRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service
public class VisualInspectionTestService {

    private final VisualInspectionTestRepository visualInspectionTestRepository;

    public List<VisualInspectionTest> getInspectionsForTest(UUID testUuid) {
        return visualInspectionTestRepository.findByTestUuid(testUuid);
    }

    @Transactional
    public VisualInspectionTest updateInspectionStatus(UUID inspectionTestId, ConditionStatus status) {
        VisualInspectionTest inspectionTest = visualInspectionTestRepository.findById(inspectionTestId)
                .orElseThrow(() -> new EntityNotFoundException("Inspection not found"));

        inspectionTest.setStatus(status);
        return visualInspectionTestRepository.save(inspectionTest);
    }
}
