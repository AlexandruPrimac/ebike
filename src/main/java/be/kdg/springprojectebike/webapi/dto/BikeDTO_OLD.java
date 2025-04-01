package be.kdg.springprojectebike.webapi.dto;

import be.kdg.springprojectebike.domain.bike.enums.DriveType;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class BikeDTO_OLD {

    private UUID uuid;
    private String brandName;
    private String modelName;
    private DriveType driveType;
    private UUID motorUuid;
    private UUID gearSystemUuid;
    private UUID createdByUuid;
}
