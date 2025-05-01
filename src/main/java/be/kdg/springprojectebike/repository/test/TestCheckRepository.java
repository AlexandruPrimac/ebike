package be.kdg.springprojectebike.repository.test;

import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.TestCheck;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TestCheckRepository extends JpaRepository<TestCheck, UUID> {
    List<TestCheck> findTestChecksByTest(Test test);
}
