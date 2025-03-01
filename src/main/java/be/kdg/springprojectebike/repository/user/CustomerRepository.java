package be.kdg.springprojectebike.repository.user;

import be.kdg.springprojectebike.domain.user.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    List<Customer> findByFirstNameContainingIgnoreCase(String name);
    List<Customer> findByEmailContainingIgnoreCase(String email);
    List<Customer> findByFirstNameContainingIgnoreCaseAndEmailContainingIgnoreCase(String name, String email);

}
