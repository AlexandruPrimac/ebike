package be.kdg.springprojectebike.controller.viewmodel;


import be.kdg.springprojectebike.domain.bike.Battery;
import be.kdg.springprojectebike.domain.bike.enums.BatteryHealth;

import java.time.Instant;
import java.util.UUID;

public record BatteryViewModel(
        UUID uuid,
        Integer capacity,
        Integer health,
        BatteryHealth batteryHealth,
        Instant createdAt,
        Instant updatedAt
) {
    public static BatteryViewModel from(Battery battery) {
        return new BatteryViewModel(
                battery.getUuid(),
                battery.getCapacity(),
                battery.getHealth(),
                battery.getBatteryHealth(),
                battery.getCreatedAt(),
                battery.getUpdatedAt()
        );
    }
}