package be.kdg.springprojectebike.repository.user;

import be.kdg.springprojectebike.domain.user.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AdminRepository extends JpaRepository<Admin, UUID> {

    List<Admin> findByFirstNameContainingIgnoreCase(String name);
    List<Admin> findByEmailContainingIgnoreCase(String email);
    List<Admin> findByFirstNameContainingIgnoreCaseAndEmailContainingIgnoreCase(String name, String email);

}
