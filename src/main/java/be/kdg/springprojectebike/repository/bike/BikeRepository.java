package be.kdg.springprojectebike.repository.bike;

import be.kdg.springprojectebike.domain.bike.Bike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BikeRepository extends JpaRepository<Bike, UUID> {

    @Query("SELECT b FROM Bike b " +
            "JOIN FETCH b.gearSystem gs " +
            "JOIN FETCH b.motor m")
    List<Bike> findAllBikesWithGearSystemAndMotor();

}
