package be.kdg.springprojectebike.api;

import be.kdg.springprojectebike.api.dto.TestDTO;
import be.kdg.springprojectebike.api.dto.UserDTO;
import be.kdg.springprojectebike.api.dto.TechnicianDTO;
import be.kdg.springprojectebike.api.dto.CreateTestDTO;
import be.kdg.springprojectebike.domain.user.CustomUserDetails;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.service.user.TechnicianService;
import be.kdg.springprojectebike.service.test.TestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/technicians")
@RequiredArgsConstructor
public class TechnicianApiController {

    private final TechnicianService technicianService;
    private final TestService testService;

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllTechnicians(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "email", required = false) String email) {
        List<UserDTO> users = technicianService.findAllTechnicians(name, email);
        return ResponseEntity.ok(users);
    }

    @PostMapping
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

    @PostMapping("/tests")
    @PreAuthorize("hasRole('TECHNICIAN')")
    public ResponseEntity<TestDTO> createTest(@Valid @RequestBody CreateTestDTO dto) {
        Test createdTest = testService.createTest(dto.getTechnicianId(), dto.getBikeId());

        TestDTO responseDTO = new TestDTO(
                createdTest.getUuid(),
                createdTest.getTestStatus(),
                createdTest.getCustomerBike().getUuid(),
                createdTest.getTechnician().getUuid(),
                createdTest.getLocation() != null ? createdTest.getLocation().getUuid() : null,
                createdTest.getScore() != null ? createdTest.getScore().getUuid() : null
        );

        return ResponseEntity.ok(responseDTO);
    }
}