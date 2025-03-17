package be.kdg.springprojectebike.repository.bike;

import be.kdg.springprojectebike.domain.bike.Motor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MotorRepository extends JpaRepository<Motor, UUID> {
}
