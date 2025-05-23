package be.kdg.springprojectebike.processor;

import be.kdg.springprojectebike.domain.test.DataPoint;
import lombok.extern.slf4j.Slf4j;

import java.util.DoubleSummaryStatistics;
import java.util.List;

@Slf4j
public class ProcessUtility {

    public static DoubleSummaryStatistics calculateStatsBySearch(List<DataPoint> points, String search) {
        DoubleSummaryStatistics stats = points.stream()
                .filter(p -> p.getName().equals(search))
                .mapToDouble(DataPoint::getValue)
                .summaryStatistics();

        log.info("{} stats: {}", search, stats);

        return stats;
    }
}
