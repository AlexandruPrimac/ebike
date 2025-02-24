package be.kdg.springprojectebike.repository.technician;

import be.kdg.springprojectebike.domain.user.Technician;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TechnicianRepository extends JpaRepository<Technician, UUID> {

}
