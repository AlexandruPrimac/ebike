package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.domain.user.Admin;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.service.user.TechnicianService;
import be.kdg.springprojectebike.service.user.UserService;
import be.kdg.springprojectebike.webapi.dto.request.add.AddTechnicianDto;
import be.kdg.springprojectebike.webapi.dto.response.AdminDto;
import be.kdg.springprojectebike.webapi.dto.response.TechnicianDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.AdminMapper;
import be.kdg.springprojectebike.webapi.dto.response.mapper.TechnicianMapper;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("api/admin-technician")
public class AdminTechnicianApiController {

    private final static Logger logger = LoggerFactory.getLogger(AdminTechnicianApiController.class);

    // Mappers
    TechnicianMapper technicianMapper;
    AdminMapper adminMapper;

    // Services
    TechnicianService technicianService;
    UserService userService;

    @Autowired
    public AdminTechnicianApiController(
            TechnicianMapper technicianMapper,
            AdminMapper adminMapper,
            TechnicianService technicianService,
            UserService userService) {
        this.technicianMapper = technicianMapper;
        this.adminMapper = adminMapper;
        this.technicianService = technicianService;
        this.userService = userService;
    }


    @PostMapping
    public ResponseEntity<TechnicianDto> addTechnician(@Valid @RequestBody final AddTechnicianDto addTechnicianDto) {
        final Technician technician = technicianService.add(addTechnicianDto.username(), addTechnicianDto.firstName(), addTechnicianDto.lastName(), addTechnicianDto.email(), addTechnicianDto.password());
        return ResponseEntity.status(HttpStatus.CREATED).body(technicianMapper.toTechnicianDto(technician));
    }

    @PatchMapping("/{id}/promote")
    public ResponseEntity<AdminDto> promoteTechnicianToAdmin(@PathVariable UUID id) {
        logger.info("Received promote request for technician {}", id);
        Admin promotedAdmin = userService.promoteTechnicianToAdmin(id);

        if (promotedAdmin == null) {
            return ResponseEntity.notFound().build();
        }

        AdminDto adminDto = adminMapper.toAdminDto(promotedAdmin);
        return ResponseEntity.ok(adminDto);
    }


}
