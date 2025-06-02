package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.location.Location;
import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.enums.TestStatus;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.webapi.dto.response.TestDto;
import java.time.Instant;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-02T11:22:58+0200",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.12.1.jar, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class TestMapperImpl implements TestMapper {

    @Override
    public TestDto toTestDto(Test test) {
        if ( test == null ) {
            return null;
        }

        UUID customerBikeId = null;
        UUID technicianId = null;
        UUID locationId = null;
        UUID uuid = null;
        TestStatus testStatus = null;
        Instant createdAt = null;
        Instant updatedAt = null;

        customerBikeId = testCustomerBikeUuid( test );
        technicianId = testTechnicianUuid( test );
        locationId = testLocationUuid( test );
        uuid = test.getUuid();
        testStatus = test.getTestStatus();
        createdAt = test.getCreatedAt();
        updatedAt = test.getUpdatedAt();

        TestDto testDto = new TestDto( uuid, testStatus, customerBikeId, technicianId, locationId, createdAt, updatedAt );

        return testDto;
    }

    private UUID testCustomerBikeUuid(Test test) {
        CustomerBike customerBike = test.getCustomerBike();
        if ( customerBike == null ) {
            return null;
        }
        return customerBike.getUuid();
    }

    private UUID testTechnicianUuid(Test test) {
        Technician technician = test.getTechnician();
        if ( technician == null ) {
            return null;
        }
        return technician.getUuid();
    }

    private UUID testLocationUuid(Test test) {
        Location location = test.getLocation();
        if ( location == null ) {
            return null;
        }
        return location.getUuid();
    }
}
