package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.webapi.dto.BikeDTO;
import be.kdg.springprojectebike.webapi.dto.GearSystemDTO;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.bike.BikeService;
import be.kdg.springprojectebike.service.bike.GearSystemService;
import be.kdg.springprojectebike.service.bike.MotorService;
import be.kdg.springprojectebike.webapi.dto.response.MotorDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.MotorMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/bikes")
public class BikeApiController {

    private final static Logger logger = LoggerFactory.getLogger(BikeApiController.class);

    private final BikeService bikeService;
    private final MotorService motorService;
    private final GearSystemService gearSystemService;
    private final MotorMapper motorMapper;

    public BikeApiController(BikeService bikeService, MotorService motorService, GearSystemService gearSystemService, MotorMapper motorMapper) {
        this.bikeService = bikeService;
        this.motorService = motorService;
        this.gearSystemService = gearSystemService;
        this.motorMapper = motorMapper;
    }

    @GetMapping
    public ResponseEntity<List<BikeDTO>> getAllBikes() {
        return ResponseEntity.ok(bikeService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BikeDTO> getBikeById(@PathVariable("id") UUID id) {
        BikeDTO bikeDTO = bikeService.findBikeById(id);
        return ResponseEntity.ok(bikeDTO);
    }

    @PostMapping
    public ResponseEntity<BikeDTO> createBike(@RequestBody BikeDTO bikeDTO, @AuthenticationPrincipal CustomUserDetails userDetails) {
        BikeDTO createdBike = bikeService.addBikeModel(userDetails.getId(), bikeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBike);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BikeDTO> updateBike(@PathVariable UUID id, @RequestBody BikeDTO bikeDTO, @AuthenticationPrincipal CustomUserDetails userDetails) {
        BikeDTO updatedBike = bikeService.updateBike(id, userDetails.getId(), bikeDTO);
        return ResponseEntity.ok(updatedBike);
    }

    @GetMapping("/motors")
    public ResponseEntity<List<MotorDto>> getAllMotors() {
        final List<MotorDto> motorDtos = motorService.findAll().stream()
                .map(motorMapper::toMotorDto)
                .toList();

        return ResponseEntity.ok(motorDtos);
    }

    @GetMapping("/gear-systems")
    public ResponseEntity<List<GearSystemDTO>> getAllGearSystems() {
        return ResponseEntity.ok(gearSystemService.findAll());
    }


}
