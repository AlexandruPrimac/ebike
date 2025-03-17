package be.kdg.springprojectebike.api.dto;

import be.kdg.springprojectebike.domain.test.enums.TestStatus;
import java.util.UUID;

public class TestDTO {
    private UUID uuid;
    private TestStatus testStatus;
    private UUID customerBikeId;
    private UUID technicianId;
    private UUID locationId;
    private UUID scoreId;

    public TestDTO(UUID uuid, TestStatus testStatus, UUID customerBikeId, UUID technicianId, UUID locationId, UUID scoreId) {
        this.uuid = uuid;
        this.testStatus = testStatus;
        this.customerBikeId = customerBikeId;
        this.technicianId = technicianId;
        this.locationId = locationId;
        this.scoreId = scoreId;
    }

    // Getters
    public UUID getUuid() { return uuid; }
    public TestStatus getTestStatus() { return testStatus; }
    public UUID getCustomerBikeId() { return customerBikeId; }
    public UUID getTechnicianId() { return technicianId; }
    public UUID getLocationId() { return locationId; }
    public UUID getScoreId() { return scoreId; }
}