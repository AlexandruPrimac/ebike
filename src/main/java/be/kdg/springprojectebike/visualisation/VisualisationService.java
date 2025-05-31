package be.kdg.springprojectebike.visualisation;

import be.kdg.springprojectebike.domain.test.DataFrame;
import be.kdg.springprojectebike.domain.test.DataPoint;
import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import be.kdg.springprojectebike.repository.test.DataFrameRepository;
import be.kdg.springprojectebike.repository.test.TestPlannedTestRepository;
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
    private final TestPlannedTestRepository testPlannedRepo;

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
            "engineRpm"
    );

    public Map<String, List<Double>> getMetricData(UUID testUuid) {
        TestPlannedTest testPlannedTest = testPlannedRepo.findByIdWithDataFrames(testUuid)
                .orElseThrow(() -> new IllegalArgumentException("TestPlannedTest not found"));

        Map<String, List<Double>> metricValues = new HashMap<>();
        for (String metric : ALL_METRICS) {
            metricValues.put(metric, new ArrayList<>());
        }

        for (DataFrame dataFrame : testPlannedTest.getDataFrames()) {
            for (DataPoint dataPoint : dataFrame.getDataPoints()) {
                if (ALL_METRICS.contains(dataPoint.getName()) && dataPoint.getValue() != null) {
                    metricValues.get(dataPoint.getName()).add(dataPoint.getValue());
                }
            }
        }

        return metricValues;
    }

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
