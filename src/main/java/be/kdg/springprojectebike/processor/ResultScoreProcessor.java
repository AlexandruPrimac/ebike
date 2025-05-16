package be.kdg.springprojectebike.processor;

import be.kdg.springprojectebike.domain.test.Score;
import be.kdg.springprojectebike.domain.test.enums.Grade;
import be.kdg.springprojectebike.repository.report.ScoreRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@AllArgsConstructor
public class ResultScoreProcessor {

    private final ScoreRepository scoreRepository;

    public Score process(int resultOverViewScore, int batterTestScore, int BearingTestScore, int nominalLoadTestScore){

        //Do Process Later (add visual Inspection + Function Operation)
        int totalScore = (resultOverViewScore + batterTestScore + BearingTestScore + nominalLoadTestScore) / 4;

        Score score = new Score();
        score.setScore(totalScore);
        score.setGrade(Grade.GOOD);

        scoreRepository.save(score);

        return score;
    }

}
