package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.location.Location;
import be.kdg.springprojectebike.webapi.dto.response.LocationDto;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-02T11:22:58+0200",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.12.1.jar, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class LocationMapperImpl implements LocationMapper {

    @Override
    public LocationDto toLocationDto(Location location) {
        if ( location == null ) {
            return null;
        }

        UUID uuid = null;
        String workshopName = null;
        String address = null;
        String city = null;
        String postalCode = null;

        uuid = location.getUuid();
        workshopName = location.getWorkshopName();
        address = location.getAddress();
        city = location.getCity();
        postalCode = location.getPostalCode();

        String country = null;

        LocationDto locationDto = new LocationDto( uuid, workshopName, address, city, country, postalCode );

        return locationDto;
    }
}
