package be.kdg.springprojectebike.repository.test;

import be.kdg.springprojectebike.domain.test.VisualInspectionTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface VisualInspectionTestRepository extends JpaRepository<VisualInspectionTest, UUID> {

    List<VisualInspectionTest> findByTestUuid(UUID testUuid);
}
