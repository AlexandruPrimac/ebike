package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.visualisation.VisualisationService;
import be.kdg.springprojectebike.visualisation.dto.MeasurementDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * REST endpoint that feeds the JavaScript chart with aggregated sensor data.
 *
 * Example request:
 *   GET /api/tests/5fe037b9-6e1e-4d8d-93e2-b4c8a9c2edc0/measurements
 *       ?metrics=batteryVoltage,motorPower&interval=PT10S&normalised=true
 */
@RestController
@RequestMapping("/api/tests/{id:[0-9a-fA-F\\-]{36}}/measurements") // Only match valid UUIDs
@RequiredArgsConstructor
public class VisualisationController {

    private final VisualisationService service;

    @GetMapping
    public ResponseEntity<List<MeasurementDTO>> fetch(
            @PathVariable UUID id,
            @RequestParam(name = "metrics", required = false) Set<String> metrics,
            @RequestParam(name = "interval", defaultValue = "PT1S") String interval,
            @RequestParam(name = "normalised", defaultValue = "false") boolean normalised) {

        Duration bucket = Duration.parse(interval);       // e.g. PT10S, PT1M, PT5M
        Set<String> metricSet = metrics == null ? Collections.emptySet() : metrics;

        List<MeasurementDTO> data = service.getSeries(id, metricSet, bucket, normalised);
        return ResponseEntity.ok(data);
    }
}
