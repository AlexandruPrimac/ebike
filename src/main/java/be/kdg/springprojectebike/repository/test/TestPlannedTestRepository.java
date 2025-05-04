package be.kdg.springprojectebike.repository.test;

import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TestPlannedTestRepository extends JpaRepository<TestPlannedTest, UUID> {
    List<TestPlannedTest> findTestPlannedTestsByTest(Test test);

    @Query("SELECT t FROM TestPlannedTest t LEFT JOIN FETCH t.dataFrames WHERE t.uuid = :uuid")
    Optional<TestPlannedTest> findByIdWithDataFrames(@Param("uuid") UUID uuid);

}
