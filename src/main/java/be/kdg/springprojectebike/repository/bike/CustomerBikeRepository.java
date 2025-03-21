package be.kdg.springprojectebike.repository.bike;

import be.kdg.springprojectebike.domain.bike.CustomerBike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface CustomerBikeRepository extends JpaRepository<CustomerBike, UUID> {

    @Query("SELECT cb FROM CustomerBike cb " +
            "LEFT JOIN FETCH cb.battery " +  // Fetch the battery
            "LEFT JOIN FETCH cb.bike b " +  // Fetch the associated Bike entity
            "LEFT JOIN FETCH cb.customer c " +  // Fetch the customer
            "LEFT JOIN FETCH b.motor " +  // Fetch Motor from Bike
            "LEFT JOIN FETCH b.gearSystem " +  // Fetch GearSystem from Bike
            "WHERE cb.customer.uuid = :customerId")
    List<CustomerBike> findByCustomerUuid(@Param("customerId") UUID customerId);

}
