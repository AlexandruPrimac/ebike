package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.bike.Motor;
import be.kdg.springprojectebike.webapi.dto.response.MotorDto;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-02T11:22:58+0200",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.12.1.jar, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class MotorMapperImpl implements MotorMapper {

    @Override
    public MotorDto toMotorDto(Motor motor) {
        if ( motor == null ) {
            return null;
        }

        UUID uuid = null;
        String motorType = null;
        Integer maxAssistance = null;
        Integer maxMotorPower = null;
        Integer nominalMotorPower = null;
        Integer motorTorque = null;

        uuid = motor.getUuid();
        motorType = motor.getMotorType();
        maxAssistance = motor.getMaxAssistance();
        maxMotorPower = motor.getMaxMotorPower();
        nominalMotorPower = motor.getNominalMotorPower();
        motorTorque = motor.getMotorTorque();

        MotorDto motorDto = new MotorDto( uuid, motorType, maxAssistance, maxMotorPower, nominalMotorPower, motorTorque );

        return motorDto;
    }
}
