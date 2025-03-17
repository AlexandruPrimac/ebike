package be.kdg.springprojectebike.repository.bike;

import be.kdg.springprojectebike.domain.bike.GearSystem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface GearSystemRepository extends JpaRepository<GearSystem, UUID> {
}
