package be.kdg.springprojectebike.repository.bike;

import be.kdg.springprojectebike.domain.bike.Bike;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface BikeRepository extends JpaRepository<Bike, UUID> {

    @Query("SELECT b FROM Bike b " +
            "JOIN FETCH b.gearSystem gs " +
            "JOIN FETCH b.motor m")
    List<Bike> findAllBikesWithGearSystemAndMotor();

    Page<Bike> findAll(Specification<Bike> spec, Pageable pageable);
}
