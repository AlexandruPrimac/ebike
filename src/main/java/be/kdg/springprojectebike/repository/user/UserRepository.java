package be.kdg.springprojectebike.repository.user;

import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.domain.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    List<User> findByFirstNameContainingIgnoreCase(String name);
    List<User> findByEmailContainingIgnoreCase(String email);
    List<User> findByFirstNameContainingIgnoreCaseAndEmailContainingIgnoreCase(String name, String email);

    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
}
