package be.kdg.springprojectebike.repository.user;

import be.kdg.springprojectebike.domain.user.Technician;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TechnicianRepository extends JpaRepository<Technician, UUID> {

    List<Technician> findByFirstNameContainingIgnoreCase(String name);
    List<Technician> findByEmailContainingIgnoreCase(String email);
    List<Technician> findByFirstNameContainingIgnoreCaseAndEmailContainingIgnoreCase(String name, String email);

}
