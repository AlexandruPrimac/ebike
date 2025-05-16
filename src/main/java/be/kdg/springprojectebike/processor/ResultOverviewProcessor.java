package be.kdg.springprojectebike.processor;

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
import java.util.stream.Collectors;

@Slf4j
@Component
@AllArgsConstructor
public class ResultOverviewProcessor {

    private final ResultOverviewRepository resultOverviewRepository;

    public ResultOverview process(List<DataFrame> dataFrames) {
        List<DataPoint> allPoints = dataFrames.stream()
                .flatMap(df -> df.getDataPoints().stream())
                .collect(Collectors.toList());

        //To-do Calculations

        //MotorPowerMax
        OverviewBase motorPowerMax = new OverviewBase();
        motorPowerMax.setTest(TestTypes.MOTOR_POWER_MAX);
        motorPowerMax.setResult(566);
        motorPowerMax.setDeviation(5.7);
        motorPowerMax.setUnit(Unit.WATT);

        //MotorTorqueMax
        OverviewBase motorTorqueMax = new OverviewBase();
        motorTorqueMax.setTest(TestTypes.MOTOR_POWER_MAX);
        motorTorqueMax.setResult(81);
        motorTorqueMax.setDeviation(4.7);
        motorTorqueMax.setUnit(Unit.NEWTON_METER);

        //AssistPower
        OverviewBase assistPower = new OverviewBase();
        assistPower.setTest(TestTypes.ASSIST_POWER);
        assistPower.setResult(322);
        assistPower.setDeviation(3.5);
        assistPower.setUnit(Unit.WATT);

        //WheelPowerMax
        OverviewBase wheelPowerMax = new OverviewBase();
        wheelPowerMax.setTest(TestTypes.ASSIST_POWER);
        wheelPowerMax.setResult(509);
        wheelPowerMax.setDeviation(15.2);
        wheelPowerMax.setUnit(Unit.WATT);


        ResultOverview resultOverview = new ResultOverview();
        resultOverview.setMotorPowerMax(motorPowerMax);
        resultOverview.setMotorTorqueMax(motorTorqueMax);
        resultOverview.setAssistPower(assistPower);
        resultOverview.setWheelPowerMax(wheelPowerMax);
        resultOverview.setScore(92);

        ResultOverview overview = resultOverviewRepository.save(resultOverview);
        return resultOverview;
    }
}
