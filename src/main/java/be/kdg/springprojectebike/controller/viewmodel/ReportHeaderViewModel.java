package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.test.Score;

import java.time.Instant;

public record ReportHeaderViewModel(
        String location,
        Instant date,
        String grade,
        Integer score
) {

    public static ReportHeaderViewModel from(String location, Instant date, Score score) {
        return new ReportHeaderViewModel(
          location,
          date,
          score.getGrade().getDisplayName(),
          score.getScore()
        );
    }
}
