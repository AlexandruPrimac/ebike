package be.kdg.springprojectebike.repository.admin;

import be.kdg.springprojectebike.domain.user.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AdminRepository extends JpaRepository<Admin, UUID> {
}
