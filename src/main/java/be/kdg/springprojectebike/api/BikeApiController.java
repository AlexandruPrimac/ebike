package be.kdg.springprojectebike.api;

import be.kdg.springprojectebike.api.dto.BikeDTO;
import be.kdg.springprojectebike.api.dto.CreateCustomerBikeDTO;
import be.kdg.springprojectebike.api.dto.GearSystemDTO;
import be.kdg.springprojectebike.api.dto.MotorDTO;
import be.kdg.springprojectebike.domain.user.CustomUserDetails;
import be.kdg.springprojectebike.service.bike.BikeService;
import be.kdg.springprojectebike.service.bike.GearSystemService;
import be.kdg.springprojectebike.service.bike.MotorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bikes")
public class BikeApiController {

    private final static Logger logger = LoggerFactory.getLogger(BikeApiController.class);

    private final BikeService bikeService;
    private final MotorService motorService;
    private final GearSystemService gearSystemService;

    public BikeApiController(BikeService bikeService, MotorService motorService, GearSystemService gearSystemService) {
        this.bikeService = bikeService;
        this.motorService = motorService;
        this.gearSystemService = gearSystemService;
    }

    @GetMapping
    public ResponseEntity<List<BikeDTO>> getAllBikes() {
        return ResponseEntity.ok(bikeService.findAll());
    }

    @PostMapping
    public ResponseEntity<BikeDTO> createBike(@RequestBody BikeDTO bikeDTO, @AuthenticationPrincipal CustomUserDetails userDetails) {
        BikeDTO createdBike = bikeService.addBikeModel(userDetails.getId(), bikeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBike);
    }


    @GetMapping("/motors")
    public ResponseEntity<List<MotorDTO>> getAllMotors() {
        return ResponseEntity.ok(motorService.findAll());
    }

    @GetMapping("/gear-systems")
    public ResponseEntity<List<GearSystemDTO>> getAllGearSystems() {
        return ResponseEntity.ok(gearSystemService.findAll());
    }


}
