package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.test.PlannedTest;
import be.kdg.springprojectebike.domain.test.enums.TestDuration;
import be.kdg.springprojectebike.webapi.dto.response.PlannedTestDto;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-02T11:22:58+0200",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.12.1.jar, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class PlannedTestMapperImpl implements PlannedTestMapper {

    @Override
    public PlannedTestDto toPlannedTestDto(PlannedTest plannedTest) {
        if ( plannedTest == null ) {
            return null;
        }

        UUID uuid = null;
        String testName = null;
        TestDuration testDuration = null;

        uuid = plannedTest.getUuid();
        testName = plannedTest.getTestName();
        testDuration = plannedTest.getTestDuration();

        PlannedTestDto plannedTestDto = new PlannedTestDto( uuid, testName, testDuration );

        return plannedTestDto;
    }
}
