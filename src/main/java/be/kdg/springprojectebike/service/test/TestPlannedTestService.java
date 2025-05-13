package be.kdg.springprojectebike.service.test;


import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import be.kdg.springprojectebike.repository.test.TestPlannedTestRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class TestPlannedTestService {

    private final TestPlannedTestRepository testPlannedTestRepository;

    @Transactional
    public TestPlannedTest getPlannedTestById(UUID plannedTestUuid) {
        TestPlannedTest testPlannedTest = testPlannedTestRepository.findByIdWithDataFrames(plannedTestUuid)
                .orElseThrow(() -> new IllegalArgumentException("TestPlannedTest not found"));

        //Force Load Datapoints
        testPlannedTest.getDataFrames().forEach(df -> df.getDataPoints().size());
        testPlannedTest.getReport();

        return testPlannedTest;
    }

}
