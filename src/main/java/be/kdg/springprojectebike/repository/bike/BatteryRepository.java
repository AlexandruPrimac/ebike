package be.kdg.springprojectebike.repository.bike;

import be.kdg.springprojectebike.domain.bike.Battery;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BatteryRepository extends JpaRepository<Battery, UUID> {
}
