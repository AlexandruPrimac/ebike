package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.test.PlannedTest;
import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import be.kdg.springprojectebike.domain.test.enums.PlannedTestStatus;
import be.kdg.springprojectebike.webapi.dto.response.TestPlannedTestDto;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-02T11:22:58+0200",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.12.1.jar, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class TestPlannedTestMapperImpl implements TestPlannedTestMapper {

    @Override
    public TestPlannedTestDto toDto(TestPlannedTest testPlannedTest) {
        if ( testPlannedTest == null ) {
            return null;
        }

        UUID uuid = null;
        UUID apiTestUuid = null;
        UUID testUuid = null;
        UUID plannedTestUuid = null;
        PlannedTestStatus status = null;

        uuid = testPlannedTest.getUuid();
        apiTestUuid = testPlannedTest.getApiTestUuid();
        testUuid = testPlannedTestTestUuid( testPlannedTest );
        plannedTestUuid = testPlannedTestPlannedTestUuid( testPlannedTest );
        status = testPlannedTest.getStatus();

        TestPlannedTestDto testPlannedTestDto = new TestPlannedTestDto( uuid, apiTestUuid, testUuid, plannedTestUuid, status );

        return testPlannedTestDto;
    }

    private UUID testPlannedTestTestUuid(TestPlannedTest testPlannedTest) {
        Test test = testPlannedTest.getTest();
        if ( test == null ) {
            return null;
        }
        return test.getUuid();
    }

    private UUID testPlannedTestPlannedTestUuid(TestPlannedTest testPlannedTest) {
        PlannedTest plannedTest = testPlannedTest.getPlannedTest();
        if ( plannedTest == null ) {
            return null;
        }
        return plannedTest.getUuid();
    }
}
