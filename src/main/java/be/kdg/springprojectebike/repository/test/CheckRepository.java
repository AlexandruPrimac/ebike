package be.kdg.springprojectebike.repository.test;

import be.kdg.springprojectebike.domain.test.Check;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CheckRepository extends JpaRepository<Check, UUID> {
}
