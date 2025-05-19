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

        //MotorPowerMax
        OverviewBase motorPowerMax = calculateMotorPowerMax(allPoints, bike);

        //MotorTorqueMax
        OverviewBase motorTorqueMax = calculateMotorTorqueMax(allPoints, bike);

        //AssistPower
        OverviewBase assistPower = calculateAssistPower(allPoints, bike);

        //WheelPowerMax
        OverviewBase wheelPowerMax = calculateWheelPower(allPoints, bike);

        ResultOverview resultOverview = new ResultOverview();
        resultOverview.setMotorPowerMax(motorPowerMax);
        resultOverview.setMotorTorqueMax(motorTorqueMax);
        resultOverview.setAssistPower(assistPower);
        resultOverview.setWheelPowerMax(wheelPowerMax);

        //To-do
        resultOverview.setScore(92);

        ResultOverview overview = resultOverviewRepository.save(resultOverview);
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
        //Temp Value
        double promisedMax = wheelPowerWatt + 25;
        double deviation = calculateDeviation(wheelPowerWatt, promisedMax);


        OverviewBase wheelPowerMax = new OverviewBase();
        wheelPowerMax.setTest(TestTypes.WHEEL_POWER_MAX);
        wheelPowerMax.setResult(wheelPowerWatt);
        wheelPowerMax.setDeviation(deviation);
        wheelPowerMax.setUnit(Unit.WATT);

        return wheelPowerMax;
    }

    private OverviewBase calculateAssistPower(List<DataPoint> points, Bike bike) {
        //double maxSupport = calculateStatsBySearch(points, "wheelPowerWatt").getMax();
        double maxSupport = 287;
        double promisedMax = 300;
        double deviation = calculateDeviation(maxSupport, promisedMax);

        OverviewBase assistPower = new OverviewBase();
        assistPower.setTest(TestTypes.ASSIST_POWER);
        assistPower.setResult(maxSupport);
        assistPower.setDeviation(deviation);
        assistPower.setUnit(Unit.WATT);

        return assistPower;
    }

    public double calculateDeviation(double measured, double promised) {
        if (promised == 0) return 0;
        double deviation = Math.abs((measured - promised) / promised) * 100.0;
        return Math.round(deviation * 10) / 10.0;
    }


}
