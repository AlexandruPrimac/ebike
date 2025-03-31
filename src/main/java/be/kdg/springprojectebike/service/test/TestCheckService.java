package be.kdg.springprojectebike.service.test;

import be.kdg.springprojectebike.domain.test.TestCheck;
import be.kdg.springprojectebike.repository.test.TestCheckRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class TestCheckService {

    private final TestCheckRepository testCheckRepository;

    public TestCheckService(TestCheckRepository testCheckRepository) {
        this.testCheckRepository = testCheckRepository;
    }

    public boolean markAsCompleted(UUID id) {
        Optional<TestCheck> testCheck = testCheckRepository.findById(id);
        if (testCheck.isPresent()) {
            TestCheck check = testCheck.get();
            check.setIsDone(true);
            testCheckRepository.save(check);
            return true;
        }
        return false;
    }
}
