package be.kdg.springprojectebike.webapi.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class GearSystemDTO {

    private UUID uuid;
    private String gearName;
    private String gearType;
    private Integer frontGears;
    private Integer backGears;
}
