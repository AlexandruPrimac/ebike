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

        int totalScore = (resultOverViewScore + batterTestScore + BearingTestScore + nominalLoadTestScore) / 4;

        Score score = new Score();
        score.setScore(totalScore);
        score.setGrade(calculateGrade(totalScore));

        scoreRepository.save(score);

        return score;
    }
    
    
    private Grade calculateGrade(int score){
        return
            score >= 95 ? Grade.EXCELLENT :
            score >= 80 ? Grade.VERY_GOOD :
            score >= 60 ? Grade.GOOD :
            score >= 40 ? Grade.AVERAGE :
            score >= 30 ? Grade.BELOW_AVERAGE :
            Grade.POOR;
    }


}
