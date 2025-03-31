package be.kdg.springprojectebike.webapi.dto;

import be.kdg.springprojectebike.domain.test.enums.TestDuration;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class PlannedTestDTO {

    private UUID uuid;
    private String testName;
    private TestDuration testDuration;

}
