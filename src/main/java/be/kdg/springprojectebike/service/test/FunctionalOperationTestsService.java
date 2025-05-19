package be.kdg.springprojectebike.service.test;

import be.kdg.springprojectebike.domain.test.FunctionalOperationTest;
import be.kdg.springprojectebike.domain.test.enums.FunctionStatus;
import be.kdg.springprojectebike.repository.test.FunctionalOperationTestRepository;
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
public class FunctionalOperationTestsService
{
    private final FunctionalOperationTestRepository functionalOperationTestRepository;


    public List<FunctionalOperationTest> getFunctionForTest(UUID testUuid) {
        return functionalOperationTestRepository.findByTestUuid(testUuid);
    }

    @Transactional
    public FunctionalOperationTest updateFunctionalOperationTest(UUID functionTestUuid, FunctionStatus functionStatus) {
        FunctionalOperationTest functionalOperationTest = functionalOperationTestRepository.findById(functionTestUuid)
                .orElseThrow(() -> new EntityNotFoundException("Functional Operation not found"));

        functionalOperationTest.setStatus(functionStatus);

        return functionalOperationTestRepository.save(functionalOperationTest);
    }
}
