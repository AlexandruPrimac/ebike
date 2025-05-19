package be.kdg.springprojectebike.repository.test;

import be.kdg.springprojectebike.domain.test.VisualInspection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface VisualInspectionRepository extends JpaRepository<VisualInspection, UUID> {
    boolean existsByNameIgnoreCase(String name);
}
