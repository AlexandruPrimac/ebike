package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.bike.GearSystem;
import be.kdg.springprojectebike.domain.bike.Motor;
import be.kdg.springprojectebike.domain.bike.enums.DriveType;
import be.kdg.springprojectebike.domain.user.User;
import be.kdg.springprojectebike.webapi.dto.response.BikeDto;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-02T11:22:58+0200",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.12.1.jar, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class BikeMapperImpl implements BikeMapper {

    @Override
    public BikeDto toBikeDto(Bike bike) {
        if ( bike == null ) {
            return null;
        }

        UUID motorUuid = null;
        UUID gearSystemUuid = null;
        UUID createdByUuid = null;
        UUID uuid = null;
        String brandName = null;
        String modelName = null;
        DriveType driveType = null;

        motorUuid = bikeMotorUuid( bike );
        gearSystemUuid = bikeGearSystemUuid( bike );
        createdByUuid = bikeCreatedByUuid( bike );
        uuid = bike.getUuid();
        brandName = bike.getBrandName();
        modelName = bike.getModelName();
        driveType = bike.getDriveType();

        BikeDto bikeDto = new BikeDto( uuid, brandName, modelName, driveType, motorUuid, gearSystemUuid, createdByUuid );

        return bikeDto;
    }

    private UUID bikeMotorUuid(Bike bike) {
        Motor motor = bike.getMotor();
        if ( motor == null ) {
            return null;
        }
        return motor.getUuid();
    }

    private UUID bikeGearSystemUuid(Bike bike) {
        GearSystem gearSystem = bike.getGearSystem();
        if ( gearSystem == null ) {
            return null;
        }
        return gearSystem.getUuid();
    }

    private UUID bikeCreatedByUuid(Bike bike) {
        User createdBy = bike.getCreatedBy();
        if ( createdBy == null ) {
            return null;
        }
        return createdBy.getUuid();
    }
}
