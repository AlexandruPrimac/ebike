package be.kdg.springprojectebike.visualisation.util;

import be.kdg.springprojectebike.visualisation.dto.MeasurementDTO;

import java.util.DoubleSummaryStatistics;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Utility for min-max normalising the time-series metrics.
 *
 * <p>Usage:</p>
 * <pre>{@code
 * Map<String,DoubleSummaryStatistics> stats =
 *         NormalisationUtil.stats(dtoStream, metrics);
 *
 * List<MeasurementDTO> normalised =
 *         NormalisationUtil.apply(rawList, stats);
 * }</pre>
 */
public final class NormalisationUtil {

    /**
     * Compute min-max statistics for each metric.
     */
    public static Map<String, DoubleSummaryStatistics> stats(Stream<MeasurementDTO> stream,
                                                             Set<String> metrics) {

        return stream
                .flatMap(dto -> metrics.stream()
                        .map(m -> Map.entry(m, dto.values().get(m))))
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.summarizingDouble(Map.Entry::getValue)
                ));
    }

    /**
     * Return a new list where every value is scaled to [0, 1] using the stats
     * map produced by {@link #stats}.
     */
    public static List<MeasurementDTO> apply(List<MeasurementDTO> raw,
                                             Map<String, DoubleSummaryStatistics> stats) {

        return raw.stream()
                .map(dto -> {
                    Map<String, Double> scaled = new HashMap<>();
                    dto.values().forEach((metric, value) -> {
                        DoubleSummaryStatistics s = stats.get(metric);
                        double range = s.getMax() - s.getMin();
                        double norm = range == 0 ? 0.0 : (value - s.getMin()) / range;
                        scaled.put(metric, norm);
                    });
                    return new MeasurementDTO(dto.ts(), scaled);
                })
                .toList();
    }

    /** Static-only utility class. */
    private NormalisationUtil() {
        throw new AssertionError("No instances");
    }
}
