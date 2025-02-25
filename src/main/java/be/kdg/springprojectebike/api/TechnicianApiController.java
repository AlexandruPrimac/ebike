package be.kdg.springprojectebike.api;

import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.api.dto.TechnicianDTO;
import be.kdg.springprojectebike.service.technician.TechnicianService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/technicians")
public class TechnicianApiController {

    private final TechnicianService technicianService;

    public TechnicianApiController(TechnicianService technicianService) {
        this.technicianService = technicianService;
    }

    @PostMapping()
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Technician> createTechnician(@Valid @RequestBody TechnicianDTO technicianDTO) {
        Technician technician = technicianService.createTechnician(technicianDTO);
        return ResponseEntity.ok(technician);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Technician> updateTechnician(@PathVariable UUID id, @Valid @RequestBody TechnicianDTO technicianDTO) {
        Technician updatedTechnician = technicianService.updateTechnician(id, technicianDTO);
        return ResponseEntity.ok(updatedTechnician);
    }
}
