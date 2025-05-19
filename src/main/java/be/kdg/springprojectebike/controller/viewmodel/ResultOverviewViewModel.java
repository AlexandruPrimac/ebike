package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.report.ResultOverview;
import be.kdg.springprojectebike.domain.report.base.OverviewBase;

public record ResultOverviewViewModel(
        Long id,

        String motorPowerMaxName,
        String motorPowerMaxUnit,
        Double motorPowerMaxResult,
        Double motorPowerMaxDeviation,

        String motorTorqueMaxName,
        String motorTorqueMaxUnit,
        Double motorTorqueMaxResult,
        Double motorTorqueMaxDeviation,

        String maxSupportName,
        String maxSupportUnit,
        Double maxSupportResult,
        Double maxSupportDeviation,

        String wheelPowerMaxName,
        String wheelPowerMaxUnit,
        Double wheelPowerMaxResult,
        Double wheelPowerMaxDeviation,

        Integer score
) {
    public static ResultOverviewViewModel from(ResultOverview resultOverview) {

        OverviewBase motorPowerMax = resultOverview.getMotorPowerMax();
        OverviewBase motorTorqueMax = resultOverview.getMotorTorqueMax();
        OverviewBase assistPower = resultOverview.getMaxSupport();
        OverviewBase wheelPowerMax = resultOverview.getWheelPowerMax();

        return new ResultOverviewViewModel(
                resultOverview.getId(),

                motorPowerMax.getTest().getDisplayName(),
                motorPowerMax.getUnit().getSymbol(),
                motorPowerMax.getResult(),
                motorPowerMax.getDeviation(),

                motorTorqueMax.getTest().getDisplayName(),
                motorTorqueMax.getUnit().getSymbol(),
                motorTorqueMax.getResult(),
                motorTorqueMax.getDeviation(),

                assistPower.getTest().getDisplayName(),
                assistPower.getUnit().getSymbol(),
                assistPower.getResult(),
                assistPower.getDeviation(),

                wheelPowerMax.getTest().getDisplayName(),
                wheelPowerMax.getUnit().getSymbol(),
                wheelPowerMax.getResult(),
                wheelPowerMax.getDeviation(),

                resultOverview.getScore()
        );
    }
}
