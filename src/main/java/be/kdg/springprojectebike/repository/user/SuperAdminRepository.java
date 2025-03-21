package be.kdg.springprojectebike.repository.user;

import be.kdg.springprojectebike.domain.user.SuperAdmin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SuperAdminRepository extends JpaRepository<SuperAdmin, UUID> {

    List<SuperAdmin> findByFirstNameContainingIgnoreCase(String name);
    List<SuperAdmin> findByEmailContainingIgnoreCase(String email);
    List<SuperAdmin> findByFirstNameContainingIgnoreCaseAndEmailContainingIgnoreCase(String name, String email);

}
