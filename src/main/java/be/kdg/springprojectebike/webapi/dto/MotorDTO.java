package be.kdg.springprojectebike.webapi.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class MotorDTO {

    private UUID uuid;
    private String motorType;
    private Integer maxAssistance;
    private Integer maxMotorPower;
    private Integer nominalMotorPower;
    private Integer motorTorque;

}
