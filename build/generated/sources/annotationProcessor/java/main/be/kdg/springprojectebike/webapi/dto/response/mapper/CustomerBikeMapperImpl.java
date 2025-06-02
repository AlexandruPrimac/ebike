package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.bike.enums.BikeSize;
import be.kdg.springprojectebike.webapi.dto.response.CustomerBikeDto;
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
public class CustomerBikeMapperImpl implements CustomerBikeMapper {

    @Override
    public CustomerBikeDto toCustomerBikeDto(CustomerBike customerBike) {
        if ( customerBike == null ) {
            return null;
        }

        UUID uuid = null;
        String bikeName = null;
        String frameNumber = null;
        BikeSize bikeSize = null;
        Instant createdAt = null;
        Instant updatedAt = null;

        uuid = customerBike.getUuid();
        bikeName = customerBike.getBikeName();
        frameNumber = customerBike.getFrameNumber();
        bikeSize = customerBike.getBikeSize();
        createdAt = customerBike.getCreatedAt();
        updatedAt = customerBike.getUpdatedAt();

        CustomerBikeDto customerBikeDto = new CustomerBikeDto( uuid, bikeName, frameNumber, bikeSize, createdAt, updatedAt );

        return customerBikeDto;
    }
}
