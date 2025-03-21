package be.kdg.springprojectebike.webapi.dto;

import java.util.UUID;

public class CreateTestDTO {
    private UUID technicianId;
    private UUID bikeId;

    public CreateTestDTO() {}

    public CreateTestDTO(UUID technicianId, UUID bikeId) {
        this.technicianId = technicianId;
        this.bikeId = bikeId;
    }
    public UUID getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(UUID technicianId) {
        this.technicianId = technicianId;
    }

    public UUID getBikeId() {
        return bikeId;
    }

    public void setBikeId(UUID bikeId) {
        this.bikeId = bikeId;
    }
}