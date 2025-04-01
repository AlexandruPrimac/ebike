package be.kdg.springprojectebike.webapi.dto.request;

import java.util.UUID;

public record MotorDto(
        UUID uuid,
        String motorType,
        Integer maxAssistance,
        Integer maxMotorPower,
        Integer nominalMotorPower,
        Integer motorTorque
) {
}
