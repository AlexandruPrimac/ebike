package be.kdg.springprojectebike.visualisation.util;

import be.kdg.springprojectebike.visualisation.dto.MeasurementDTO;

import java.util.*;
import java.util.stream.*;

/**
 * Utility for min-max normalising the time-series metrics.
 */
public final class NormalisationUtil {

    /* ── 1. compute min / max for every metric ───────────────────── */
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

    /* ── 2. apply those stats to produce a 0-1 range list ────────── */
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

    /* ── 3. convenience wrapper used by the service ─────────────── */
    public static List<MeasurementDTO> normalise(List<MeasurementDTO> raw) {
        if (raw.isEmpty()) return raw;
        Set<String> metrics = raw.getFirst().values().keySet();
        Map<String, DoubleSummaryStatistics> s = stats(raw.stream(), metrics);
        return apply(raw, s);
    }

    private NormalisationUtil() { /* static-only */ }
}
