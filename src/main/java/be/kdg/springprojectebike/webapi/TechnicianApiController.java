package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.webapi.dto.response.UserDto;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.user.TechnicianService;
import be.kdg.springprojectebike.webapi.dto.request.AddTechnicianDto;
import be.kdg.springprojectebike.webapi.dto.request.PutTechnicianDto;
import be.kdg.springprojectebike.webapi.dto.response.TechnicianDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.TechnicianMapper;
import be.kdg.springprojectebike.webapi.dto.response.mapper.UserDtoMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/technicians")
public class TechnicianApiController {

    private final TechnicianService technicianService;

    //Mappers
    private final TechnicianMapper technicianMapper;
    private final UserDtoMapper userDtoMapper;

    public TechnicianApiController(TechnicianService technicianService, TechnicianMapper technicianMapper, UserDtoMapper userDtoMapper) {
        this.technicianService = technicianService;
        this.technicianMapper = technicianMapper;
        this.userDtoMapper = userDtoMapper;
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getAllTechnicians(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "email", required = false) String email) {
        List<UserDto> users = technicianService.findAllTechnicians(name, email).stream()
                .map(userDtoMapper::toUserDto).toList();
        return ResponseEntity.ok(users);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TechnicianDto> createTechnician(@Valid @RequestBody AddTechnicianDto addTechnicianDto) {
        TechnicianDto technicianDto = technicianMapper.toTechnicianDto(technicianService.createTechnician(addTechnicianDto));
        return ResponseEntity.ok(technicianDto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TechnicianDto> updateTechnician(@PathVariable UUID id, @Valid @RequestBody PutTechnicianDto putTechnicianDto) {
        TechnicianDto technicianDto = technicianMapper.toTechnicianDto(technicianService.updateTechnician(id, putTechnicianDto));
        return ResponseEntity.ok(technicianDto);
    }


}