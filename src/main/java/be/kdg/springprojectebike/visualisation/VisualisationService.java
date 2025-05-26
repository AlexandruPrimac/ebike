package be.kdg.springprojectebike.visualisation;

import be.kdg.springprojectebike.repository.test.DataFrameRepository;
import be.kdg.springprojectebike.visualisation.dto.MeasurementDTO;
import be.kdg.springprojectebike.visualisation.util.NormalisationUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.*;

@Service
@RequiredArgsConstructor
public class VisualisationService {

    private final DataFrameRepository repo;

    private static final List<String> ALL_METRICS =
            List.of("batteryVoltage", "batteryCurrent", "motorPower", "speed");

    public List<MeasurementDTO> getSeries(UUID testId,
                                          Set<String> metrics,
                                          Duration bucket,
                                          boolean normalised) {

        List<String> wanted = metrics.isEmpty()
                ? ALL_METRICS
                : ALL_METRICS.stream().filter(metrics::contains).toList();

        List<Object[]> rows = repo.fetchAggregated(testId, bucket.toSeconds());

        List<MeasurementDTO> raw = rows.stream()
                .map(r -> {
                    Instant ts = ((java.sql.Timestamp) r[0]).toInstant();
                    Map<String, Double> v = new HashMap<>();
                    for (int i = 0; i < wanted.size(); i++) {
                        v.put(wanted.get(i), ((Number) r[i + 1]).doubleValue());
                    }
                    return new MeasurementDTO(ts, v);
                })
                .toList();

        return normalised ? NormalisationUtil.normalise(raw) : raw;
    }
}

