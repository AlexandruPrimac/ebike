package be.kdg.springprojectebike.domain.util;

import be.kdg.springprojectebike.domain.test.Test;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TestCheckResponse {
    private boolean updatedSuccess;
    private Test test;

    public TestCheckResponse(boolean updatedSuccess, Test test) {
        this.updatedSuccess = updatedSuccess;
        this.test = test;
    }
}
