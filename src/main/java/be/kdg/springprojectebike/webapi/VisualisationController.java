package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.service.visualisation.VisualisationService;
import be.kdg.springprojectebike.webapi.dto.response.MeasurementDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.*;

@Slf4j
@RestController
@RequestMapping("/api/tests/{id:[0-9a-fA-F\\-]{36}}/measurements")
@RequiredArgsConstructor
public class VisualisationController {

    private final VisualisationService service;

    @GetMapping
    public ResponseEntity<List<MeasurementDTO>> fetch(
            @PathVariable UUID id,
            @RequestParam(name = "metrics", required = false) Set<String> metrics,
            @RequestParam(name = "interval", defaultValue = "PT1S") String interval,
            @RequestParam(name = "normalised", defaultValue = "false") boolean normalised) {

        log.info("📈 Incoming request: id={}, metrics={}, interval={}, normalised={}",
                id, metrics, interval, normalised);


        // Parse the interval to a Java Duration
        Duration bucket = Duration.parse(interval);

        // Handle empty/null metric requests
        Set<String> metricSet = metrics == null ? Collections.emptySet() : metrics;

        // Call the service to retrieve data
        List<MeasurementDTO> data = service.getSeries(id, metricSet, bucket, normalised);

        log.info("📊 Returning {} data points", data.size());
        return ResponseEntity.ok(data);
    }
}
