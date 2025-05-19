package be.kdg.springprojectebike.processor;

import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.report.ResultOverview;
import be.kdg.springprojectebike.domain.report.base.OverviewBase;
import be.kdg.springprojectebike.domain.report.enums.TestTypes;
import be.kdg.springprojectebike.domain.test.DataFrame;
import be.kdg.springprojectebike.domain.test.DataPoint;
import be.kdg.springprojectebike.domain.test.enums.Unit;
import be.kdg.springprojectebike.repository.report.ResultOverviewRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

import static be.kdg.springprojectebike.processor.ProcessUtility.calculateStatsBySearch;

@Slf4j
@Component
@AllArgsConstructor
public class ResultOverviewProcessor {

    private final ResultOverviewRepository resultOverviewRepository;

    public ResultOverview process(List<DataFrame> dataFrames, Bike bike) {
        List<DataPoint> allPoints = dataFrames.stream()
                .flatMap(df -> df.getDataPoints().stream())
                .toList();

        OverviewBase motorPowerMax = calculateMotorPowerMax(allPoints, bike);
        OverviewBase motorTorqueMax = calculateMotorTorqueMax(allPoints, bike);
        OverviewBase maxSupport = calculateMaxSupport(motorPowerMax.getResult(), bike);
        OverviewBase wheelPowerMax = calculateWheelPower(allPoints, bike);

        ResultOverview resultOverview = new ResultOverview();
        resultOverview.setMotorPowerMax(motorPowerMax);
        resultOverview.setMotorTorqueMax(motorTorqueMax);
        resultOverview.setMaxSupport(maxSupport);
        resultOverview.setWheelPowerMax(wheelPowerMax);

        //To-do
        resultOverview.setScore(calculateScore(resultOverview));

        resultOverviewRepository.save(resultOverview);
        return resultOverview;
    }

    private OverviewBase calculateMotorPowerMax(List<DataPoint> points, Bike bike) {
        double measuredMax = calculateStatsBySearch(points, "enginePowerWatt").getMax();
        double promisedMax = bike.getMotor().getMaxMotorPower();
        double deviation = calculateDeviation(measuredMax, promisedMax);

        OverviewBase motorPowerMax = new OverviewBase();
        motorPowerMax.setTest(TestTypes.MOTOR_POWER_MAX);
        motorPowerMax.setResult(measuredMax);
        motorPowerMax.setDeviation(deviation);
        motorPowerMax.setUnit(Unit.WATT);

        return motorPowerMax;
    }

    private OverviewBase calculateMotorTorqueMax(List<DataPoint> points, Bike bike) {
        double torqueMax = calculateStatsBySearch(points, "rollTorque").getMax();
        double promisedMax = bike.getMotor().getMotorTorque();

        double deviation = calculateDeviation(torqueMax, promisedMax);

        OverviewBase motorTorqueMax = new OverviewBase();
        motorTorqueMax.setTest(TestTypes.MOTOR_TORQUE_MAX);
        motorTorqueMax.setResult(torqueMax);
        motorTorqueMax.setDeviation(deviation);
        motorTorqueMax.setUnit(Unit.NEWTON_METER);

        return motorTorqueMax;
    }

    private OverviewBase calculateWheelPower(List<DataPoint> points, Bike bike) {
        double wheelPowerWatt = calculateStatsBySearch(points, "wheelPowerWatt").getMax();
        double promisedMax = bike.getMotor().getMaxWheelPower();
        double deviation = calculateDeviation(wheelPowerWatt, promisedMax);


        OverviewBase wheelPowerMax = new OverviewBase();
        wheelPowerMax.setTest(TestTypes.WHEEL_POWER_MAX);
        wheelPowerMax.setResult(wheelPowerWatt);
        wheelPowerMax.setDeviation(deviation);
        wheelPowerMax.setUnit(Unit.WATT);

        return wheelPowerMax;
    }

    private OverviewBase calculateMaxSupport(double motorDeviation, Bike bike) {
        double promisedMax = bike.getMotor().getMaxSupport();
        double maxSupport = (promisedMax/(100+motorDeviation)) * 100;
        double deviation = calculateDeviation(maxSupport, promisedMax);

        OverviewBase assistPower = new OverviewBase();
        assistPower.setTest(TestTypes.MAX_SUPPORT);
        assistPower.setResult(Math.round(maxSupport * 10) / 10.0);
        assistPower.setDeviation(deviation);
        assistPower.setUnit(Unit.PERCENTAGE);

        return assistPower;
    }

    private double calculateDeviation(double measured, double promised) {
        if (promised == 0) return 0;
        double deviation = Math.abs((measured - promised) / promised) * 100.0;
        return Math.round(deviation * 10) / 10.0;
    }

    private int calculateScore(ResultOverview resultOverview) {
        double motorPowerMax = resultOverview.getMotorPowerMax().getDeviation();
        double motorTorqueMax = resultOverview.getMotorTorqueMax().getDeviation();
        double maxSupport = resultOverview.getMaxSupport().getDeviation();
        double wheelPowerMax = resultOverview.getWheelPowerMax().getDeviation();


        return (int) ((motorPowerMax + motorTorqueMax + wheelPowerMax + maxSupport) / 4);
    }

}
