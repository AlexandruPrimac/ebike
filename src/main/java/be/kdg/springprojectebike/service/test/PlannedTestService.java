package be.kdg.springprojectebike.service.test;

import be.kdg.springprojectebike.domain.test.PlannedTest;
import be.kdg.springprojectebike.repository.test.PlannedTestRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlannedTestService {

    private final Logger LOGGER = LoggerFactory.getLogger(PlannedTestService.class);

    private final PlannedTestRepository plannedTestRepository;

    public PlannedTestService(PlannedTestRepository plannedTestRepository) {
        this.plannedTestRepository = plannedTestRepository;
    }

    public List<PlannedTest> getAllPlannedTests() {
        List<PlannedTest> plannedTests = plannedTestRepository.findAll();

        LOGGER.info("Successfully retrieved all PlannedTests with count: {}", plannedTests.size());

        return plannedTests;
    }
}
