package be.kdg.springprojectebike.repository.bike;

import be.kdg.springprojectebike.domain.bike.Bike;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BikeRepository extends JpaRepository<Bike, UUID> {
}
