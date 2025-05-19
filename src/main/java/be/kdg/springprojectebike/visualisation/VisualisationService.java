package be.kdg.springprojectebike.visualisation;

import be.kdg.springprojectebike.repository.test.DataFrameRepository;
import be.kdg.springprojectebike.visualisation.dto.MeasurementDTO;
import be.kdg.springprojectebike.visualisation.util.NormalisationUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Duration;
import java.util.*;

/**
 * Gathers the aggregated sensor data for a single test and (optionally)
 * normalises it to the [0 … 1] range.
 */
@Service
@RequiredArgsConstructor
public class VisualisationService {

    private final DataFrameRepository frameRepo;

    /** Column order returned by {@link DataFrameRepository#fetchAggregated}. */
    private static final List<String> SUPPORTED_METRICS = List.of(
            "batteryVoltage",
            "batteryCurrent",
            "motorPower",
            "speed"
    );

    /**
     * @param testId      UUID of the test we’re visualising
     * @param metrics     metrics the user ticked in the UI (max 4)
     * @param bucket      bucket width (PT1S, PT10S, PT1M, PT5M)
     * @param normalised  true → scale each metric to 0-1
     */
    public List<MeasurementDTO> getSeries(UUID testId,
                                          Set<String> metrics,
                                          Duration bucket,
                                          boolean normalised) {

        // Guard against unknown metric names.
        List<String> wanted = metrics.isEmpty()
                ? SUPPORTED_METRICS
                : SUPPORTED_METRICS.stream()
                .filter(metrics::contains)
                .toList();

        // Native query buckets & averages the raw points.
        List<Object[]> rows = frameRepo.fetchAggregated(testId, bucket.toSeconds());

        List<MeasurementDTO> raw = rows.stream()
                .map(r -> new MeasurementDTO(
                        ((Timestamp) r[0]).toInstant(),
                        buildValueMap(wanted, r)
                ))
                .toList();

        if (!normalised) {
            return raw;
        }

        var stats = NormalisationUtil.stats(raw.stream(), Set.copyOf(wanted));
        return NormalisationUtil.apply(raw, stats);
    }

    /** Convert Object[] row into a {metric → value} map. */
    private static Map<String, Double> buildValueMap(List<String> wanted, Object[] row) {
        Map<String, Double> map = new HashMap<>();
        int dbIndex = 1;                         // row[0] is the timestamp
        for (String metric : SUPPORTED_METRICS) {
            if (wanted.contains(metric)) {
                map.put(metric, ((Number) row[dbIndex]).doubleValue());
            }
            dbIndex++;
        }
        return map;
    }
}


