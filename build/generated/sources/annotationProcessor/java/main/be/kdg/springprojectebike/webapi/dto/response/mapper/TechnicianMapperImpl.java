package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.webapi.dto.response.TechnicianDto;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-02T11:22:58+0200",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.12.1.jar, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class TechnicianMapperImpl implements TechnicianMapper {

    @Override
    public TechnicianDto toTechnicianDto(Technician technician) {
        if ( technician == null ) {
            return null;
        }

        UUID uuid = null;
        String username = null;
        String firstName = null;
        String lastName = null;
        String email = null;

        uuid = technician.getUuid();
        username = technician.getUsername();
        firstName = technician.getFirstName();
        lastName = technician.getLastName();
        email = technician.getEmail();

        TechnicianDto technicianDto = new TechnicianDto( uuid, username, firstName, lastName, email );

        return technicianDto;
    }
}
