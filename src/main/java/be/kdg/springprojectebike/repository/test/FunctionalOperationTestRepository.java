package be.kdg.springprojectebike.repository.test;

import be.kdg.springprojectebike.domain.test.FunctionalOperationTest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface FunctionalOperationTestRepository extends JpaRepository<FunctionalOperationTest, UUID> {

    List<FunctionalOperationTest> findByTestUuid(UUID id);
}
