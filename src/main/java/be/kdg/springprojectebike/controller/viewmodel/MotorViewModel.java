package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.bike.Motor;

import java.util.UUID;

public record MotorViewModel(
        UUID uuid,
        String motorType,
        Integer maxAssistance,
        Integer maxMotorPower,
        Integer nominalMotorPower,
        Integer motorTorque,
        Integer maxSupport
) {
    public static MotorViewModel from(Motor motor) {
        return new MotorViewModel(
                motor.getUuid(),
                motor.getMotorType(),
                motor.getMaxAssistance(),
                motor.getMaxMotorPower(),
                motor.getNominalMotorPower(),
                motor.getMotorTorque(),
                motor.getMaxSupport()
        );
    }
}