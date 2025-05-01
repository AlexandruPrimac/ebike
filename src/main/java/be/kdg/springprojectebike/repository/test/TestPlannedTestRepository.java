package be.kdg.springprojectebike.repository.test;

import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TestPlannedTestRepository extends JpaRepository<TestPlannedTest, UUID> {
    List<TestPlannedTest> findTestPlannedTestsByTest(Test test);
}
