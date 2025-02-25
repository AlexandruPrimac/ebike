package be.kdg.springprojectebike.api;

import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.api.dto.TechnicianDTO;
import be.kdg.springprojectebike.service.technician.TechnicianService;
import be.kdg.springprojectebike.service.user.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/technicians")
public class TechnicianController {

    private final TechnicianService technicianService;

    public TechnicianController(TechnicianService technicianService) {
        this.technicianService = technicianService;
    }

    @PostMapping()
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Technician> createTechnician(@RequestBody TechnicianDTO technicianDTO) {
        Technician technician = technicianService.createTechnician(technicianDTO);
        return ResponseEntity.ok(technician);
    }
}
