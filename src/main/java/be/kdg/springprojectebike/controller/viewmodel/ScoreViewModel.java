package be.kdg.springprojectebike.controller.viewmodel;


import be.kdg.springprojectebike.domain.test.Score;
import be.kdg.springprojectebike.domain.test.enums.Grade;

import java.util.UUID;

public record ScoreViewModel(
        UUID uuid,
        Integer score,
        Grade grade
) {
    public static ScoreViewModel from(Score score) {
        return new ScoreViewModel(
                score.getUuid(),
                score.getScore(),
                score.getGrade()
        );
    }
}