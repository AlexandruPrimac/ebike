package be.kdg.springprojectebike.api;

import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.api.dto.TechnicianDTO;
import be.kdg.springprojectebike.service.user.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/technicians")
public class TechnicianController {

    private final UserService userService;

    public TechnicianController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping()
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Technician> createTechnician(@RequestBody TechnicianDTO technicianDTO) {
        Technician technician = userService.createTechnician(technicianDTO);
        return ResponseEntity.ok(technician);
    }
}
