package be.kdg.springprojectebike.repository.user;

import be.kdg.springprojectebike.domain.user.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
    
}
