package be.kdg.springprojectebike.repository.location;

import be.kdg.springprojectebike.domain.location.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Repository
public interface LocationRepository extends JpaRepository<Location, UUID> {
    boolean existsById(UUID id);

    @Modifying
    @Transactional
    @Query(value = "UPDATE tests SET location_uuid = NULL WHERE location_uuid = :locationId", nativeQuery = true)
    void detachTestsFromLocation(@Param("locationId") UUID locationId);

    List<Location> findByWorkshopNameContainingIgnoreCase(String workshopName);
}
