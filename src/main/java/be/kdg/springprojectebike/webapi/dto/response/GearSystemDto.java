package be.kdg.springprojectebike.webapi.dto.response;

import java.util.UUID;

public record GearSystemDto(
        UUID uuid,
        String gearName,
        String gearType,
        Integer frontGears,
        Integer backGears
) {
}
