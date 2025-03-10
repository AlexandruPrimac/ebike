package be.kdg.springprojectebike.api;

import be.kdg.springprojectebike.api.dto.BikeDTO;
import be.kdg.springprojectebike.service.bike.BikeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/bikes")
public class BikeApiController {

    private final static Logger logger = LoggerFactory.getLogger(BikeApiController.class);

    private final BikeService bikeService;

    public BikeApiController(BikeService bikeService) {
        this.bikeService = bikeService;
    }

    @GetMapping
    public ResponseEntity<List<BikeDTO>> getAllBikes() {
        return ResponseEntity.ok(bikeService.findAll());
    }
}
