package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.webapi.dto.GearSystemDTO;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.bike.BikeService;
import be.kdg.springprojectebike.service.bike.GearSystemService;
import be.kdg.springprojectebike.service.bike.MotorService;
import be.kdg.springprojectebike.webapi.dto.request.AddBikeDto;
import be.kdg.springprojectebike.webapi.dto.request.PatchBikeDto;
import be.kdg.springprojectebike.webapi.dto.response.BikeDto;
import be.kdg.springprojectebike.webapi.dto.response.MotorDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.BikeMapper;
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

    //Mappers
    private final MotorMapper motorMapper;
    private final BikeMapper bikeMapper;

    public BikeApiController(BikeService bikeService, MotorService motorService, GearSystemService gearSystemService, MotorMapper motorMapper, BikeMapper bikeMapper) {
        this.bikeService = bikeService;
        this.motorService = motorService;
        this.gearSystemService = gearSystemService;
        this.motorMapper = motorMapper;
        this.bikeMapper = bikeMapper;
    }

    @GetMapping
    public ResponseEntity<List<BikeDto>> getAllBikes() {
        final List<BikeDto> bikeDtos = bikeService.findAll().stream()
                .map(bikeMapper::toBikeDto)
                .toList();

        return ResponseEntity.ok(bikeDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BikeDto> getBikeById(@PathVariable("id") UUID id) {
        final BikeDto bikeDto = bikeMapper.toBikeDto(bikeService.findBikeById(id));
        return ResponseEntity.ok(bikeDto);
    }

    @PostMapping
    public ResponseEntity<BikeDto> createBike(@RequestBody AddBikeDto addBikeDto, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final BikeDto createdBike = bikeMapper.toBikeDto(bikeService.addBikeModel(userDetails.getId(), addBikeDto));

        return ResponseEntity.status(HttpStatus.CREATED).body(createdBike);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<BikeDto> updateBike(@PathVariable UUID id, @RequestBody PatchBikeDto patchBikeDto, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final BikeDto updatedBike = bikeMapper.toBikeDto(bikeService.updateBike(id, userDetails.getId(), patchBikeDto));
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
