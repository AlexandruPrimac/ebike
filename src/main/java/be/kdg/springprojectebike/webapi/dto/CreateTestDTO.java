package be.kdg.springprojectebike.webapi.dto;

import be.kdg.springprojectebike.domain.test.enums.TestType;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@ToString
public class CreateTestDTO {
    private UUID technicianId;
    private UUID bikeId;
    private List<UUID> plannedTestIds;


    public CreateTestDTO() {}

    public CreateTestDTO(UUID technicianId, UUID bikeId, List<UUID> plannedTestIds) {
        this.technicianId = technicianId;
        this.bikeId = bikeId;
        this.plannedTestIds = plannedTestIds;
    }
}

