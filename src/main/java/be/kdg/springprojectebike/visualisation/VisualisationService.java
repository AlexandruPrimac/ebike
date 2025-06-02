package be.kdg.springprojectebike.visualisation;

import be.kdg.springprojectebike.repository.test.DataFrameRepository;
import be.kdg.springprojectebike.visualisation.dto.MeasurementDTO;
import be.kdg.springprojectebike.visualisation.util.NormalisationUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class VisualisationService {

    private final DataFrameRepository repo;

    private static final List<String> ALL_METRICS = List.of(
            "batteryVoltage",
            "batteryCurrent",
            "batteryCapacity",
            "batteryTemperatureCelsius",
            "bikeWheelSpeedKmh",
            "enginePowerWatt",
            "wheelPowerWatt",
            "torqueCrankNm",
            "cadanceRpm",
            "engineRpm",
            "motorPower",
            "speed"
    );

    public List<MeasurementDTO> getSeries(UUID testId,
                                          Set<String> metrics,
                                          Duration bucket,
                                          boolean normalised) {

        List<String> wanted = metrics.isEmpty()
                ? ALL_METRICS
                : ALL_METRICS.stream().filter(metrics::contains).toList();

        List<Object[]> rows = repo.fetchAggregated(testId, bucket.toSeconds());

        rows.stream().limit(5).forEach(r ->
                log.info("Raw row: bucket={}, r1={}, r2={}, r3={}, r4={}",
                        r[0], r[1], r[2], r[3], r[4]));

        log.info(wanted.toString());


        List<MeasurementDTO> raw = rows.stream()
                .map(r -> {
                    Instant ts = (Instant) r[0];
                    Map<String, Double> v = new HashMap<>();

                    if (wanted.contains("batteryVoltage")) {
                        v.put("batteryVoltage", ((Number) r[1]).doubleValue());
                    }
                    if (wanted.contains("batteryCurrent")) {
                        v.put("batteryCurrent", ((Number) r[2]).doubleValue());
                    }
                    if (wanted.contains("motorPower")) {
                        v.put("motorPower", ((Number) r[3]).doubleValue());
                    }
                    if (wanted.contains("speed")) {
                        v.put("speed", ((Number) r[4]).doubleValue());
                    }

                    return new MeasurementDTO(ts, v);
                })
                .toList();


        log.info("✅ getSeries(): Returning {} MeasurementDTOs", raw.size());
        return normalised ? NormalisationUtil.normalise(raw) : raw;
    }


}
