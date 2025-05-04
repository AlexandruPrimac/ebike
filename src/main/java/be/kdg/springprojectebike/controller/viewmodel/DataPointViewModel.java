package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.test.DataPoint;
import be.kdg.springprojectebike.domain.test.enums.Unit;

import java.util.List;
import java.util.UUID;

public record DataPointViewModel(
        UUID uuid,
        String name,
        Double value,
        Boolean boolValue,
        Unit unit,
        UUID dataFrameUuid
) {
    public static DataPointViewModel from(DataPoint dataPoint) {
        if (dataPoint == null) {
            return null;
        }
        return new DataPointViewModel(
                dataPoint.getUuid(),
                dataPoint.getName(),
                dataPoint.getValue(),
                dataPoint.getBoolValue(),
                dataPoint.getUnit(),
                dataPoint.getDataFrame() != null ? dataPoint.getDataFrame().getUuid() : null
        );
    }

    public static List<DataPointViewModel> fromList(List<DataPoint> dataPoints) {
        return dataPoints.stream()
                .map(DataPointViewModel::from)
                .toList();
    }
}