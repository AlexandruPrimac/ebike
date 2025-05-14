package be.kdg.springprojectebike.processor;

import be.kdg.springprojectebike.domain.report.BearingTest;
import be.kdg.springprojectebike.domain.report.base.Bearing;
import be.kdg.springprojectebike.domain.report.enums.BearingEnum;
import be.kdg.springprojectebike.domain.report.enums.ResultStatus;
import be.kdg.springprojectebike.domain.test.DataFrame;
import be.kdg.springprojectebike.domain.test.DataPoint;
import be.kdg.springprojectebike.repository.report.BearingTestRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Component
@AllArgsConstructor
public class BearingTestProcess {

    private final BearingTestRepository bearingTestRepository;

    public BearingTest process(List<DataFrame> dataFrames) {
        List<DataPoint> allPoints = dataFrames.stream()
                .flatMap(df -> df.getDataPoints().stream())
                .collect(Collectors.toList());

        //Do Later

        Bearing axles = new Bearing();
        axles.setPart(BearingEnum.AXLES);
        axles.setStatus(ResultStatus.GOOD);

        Bearing motor = new Bearing();
        motor.setPart(BearingEnum.CRANK_MOTOR);
        motor.setStatus(ResultStatus.VERY_GOOD);

        BearingTest bearingTest = new BearingTest();
        bearingTest.setAxles(axles);
        bearingTest.setMotor(motor);
        bearingTest.setScore(85);
        bearingTestRepository.save(bearingTest);

        return bearingTest;
    }
}
