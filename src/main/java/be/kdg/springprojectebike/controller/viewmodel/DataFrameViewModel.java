package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.test.DataFrame;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record DataFrameViewModel(
        UUID uuid,
        Instant timestamp,
        UUID testPlannedTestUuid,
        List<DataPointViewModel> dataPoints
) {
    public static DataFrameViewModel from(DataFrame dataFrame) {
        if (dataFrame == null) {
            return null;
        }
        return new DataFrameViewModel(
                dataFrame.getUuid(),
                dataFrame.getTimestamp(),
                dataFrame.getTestPlannedTest() != null ? dataFrame.getTestPlannedTest().getUuid() : null,
                DataPointViewModel.fromList(dataFrame.getDataPoints())
        );
    }

    public static List<DataFrameViewModel> fromList(List<DataFrame> dataFrames) {
        return dataFrames.stream()
                .map(DataFrameViewModel::from)
                .toList();
    }

    public DataPointViewModel getDataPointByName(String name) {
        if (dataPoints == null || name == null) return null;
        return dataPoints.stream()
                .filter(dp -> name.equals(dp.name()))
                .findFirst()
                .orElse(null);
    }
}