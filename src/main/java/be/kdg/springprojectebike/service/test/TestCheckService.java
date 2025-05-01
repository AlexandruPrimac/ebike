package be.kdg.springprojectebike.service.test;

import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.TestCheck;
import be.kdg.springprojectebike.domain.test.enums.TestStatus;
import be.kdg.springprojectebike.domain.util.TestCheckResponse;
import be.kdg.springprojectebike.repository.test.TestCheckRepository;
import be.kdg.springprojectebike.repository.test.TestRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TestCheckService {

    private final static Logger LOGGER = LoggerFactory.getLogger(TestCheckService.class);

    private final TestRepository testRepository;
    private final TestCheckRepository testCheckRepository;

    public TestCheckService(TestRepository testRepository, TestCheckRepository testCheckRepository) {
        this.testRepository = testRepository;
        this.testCheckRepository = testCheckRepository;
    }

    @Transactional
    public TestCheckResponse markAsCompleted(UUID id) {
        Optional<TestCheck> testCheck = testCheckRepository.findById(id);
        if (testCheck.isPresent()) {
            TestCheck check = testCheck.get();
            check.setIsDone(true);
            testCheckRepository.save(check);

            LOGGER.info("Test: {}", testCheck.get().getTest());
            return new TestCheckResponse(true, testCheck.get().getTest());
        }
        return new TestCheckResponse(false, null);
    }

    @Transactional
    public boolean completeAllChecks(Test test) {
        List<TestCheck> testCheckList = testCheckRepository.findTestChecksByTest(test);

        if (testCheckList.isEmpty() || !testCheckList.stream().allMatch(TestCheck::getIsDone)) {
            return false;
        }
        test.setTestStatus(TestStatus.TESTING);
        testRepository.save(test);

        LOGGER.info("Updating Test!");
        return true;
    }
}
