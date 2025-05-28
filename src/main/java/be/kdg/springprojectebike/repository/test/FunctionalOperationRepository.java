package be.kdg.springprojectebike.repository.test;

import be.kdg.springprojectebike.domain.test.FunctionalOperation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FunctionalOperationRepository extends JpaRepository<FunctionalOperation, UUID> {
    boolean existsByNameIgnoreCase(String name);
}
