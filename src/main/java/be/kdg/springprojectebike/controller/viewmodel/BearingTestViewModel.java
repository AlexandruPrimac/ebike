package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.report.BearingTest;
import be.kdg.springprojectebike.domain.report.base.Bearing;
import be.kdg.springprojectebike.domain.report.enums.BearingEnum;
import be.kdg.springprojectebike.domain.report.enums.ResultStatus;

public record BearingTestViewModel(
        Long id,
        String axleName,
        String axleResultStatus,
        String motorName,
        String motorResultStatus,
        Integer score
) {

    public static BearingTestViewModel from(BearingTest bearingTest) {

        Bearing axle = bearingTest.getAxles();
        Bearing motor = bearingTest.getMotor();

        return new BearingTestViewModel(
                bearingTest.getId(),
                axle.getPart().getDisplayName(),
                axle.getStatus().getDisplayName(),
                motor.getPart().getDisplayName(),
                motor.getStatus().getDisplayName(),
                bearingTest.getScore()
        );
    }
}
