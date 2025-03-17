package be.kdg.springprojectebike.repository.bike;

import be.kdg.springprojectebike.domain.bike.CustomerBike;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CustomerBikeRepository extends JpaRepository<CustomerBike, UUID> {

    List<CustomerBike> findByCustomerUuid(UUID customerId);

}
