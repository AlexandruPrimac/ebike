package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.bike.GearSystem;

import java.util.UUID;

public record GearSystemViewModel(
        UUID uuid,
        String gearName,
        String gearType,
        Integer frontGears,
        Integer backGears,
        Integer totalGears
) {
    public static GearSystemViewModel from(GearSystem gearSystem) {
        return new GearSystemViewModel(
                gearSystem.getUuid(),
                gearSystem.getGearName(),
                gearSystem.getGearType(),
                gearSystem.getFrontGears(),
                gearSystem.getBackGears(),
                gearSystem.getTotalGears()
        );
    }
}