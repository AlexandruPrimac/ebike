package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.bike.GearSystem;
import be.kdg.springprojectebike.webapi.dto.response.GearSystemDto;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-02T11:22:58+0200",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.12.1.jar, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class GearSystemMapperImpl implements GearSystemMapper {

    @Override
    public GearSystemDto toGearSystemDto(GearSystem gearSystem) {
        if ( gearSystem == null ) {
            return null;
        }

        UUID uuid = null;
        String gearName = null;
        String gearType = null;
        Integer frontGears = null;
        Integer backGears = null;

        uuid = gearSystem.getUuid();
        gearName = gearSystem.getGearName();
        gearType = gearSystem.getGearType();
        frontGears = gearSystem.getFrontGears();
        backGears = gearSystem.getBackGears();

        GearSystemDto gearSystemDto = new GearSystemDto( uuid, gearName, gearType, frontGears, backGears );

        return gearSystemDto;
    }
}
