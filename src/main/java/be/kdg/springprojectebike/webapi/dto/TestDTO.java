package be.kdg.springprojectebike.webapi.dto;

import be.kdg.springprojectebike.domain.test.enums.TestStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
public class TestDTO {
    private UUID uuid;
    private TestStatus testStatus;
    private UUID customerBikeId;
    private UUID technicianId;
    private UUID locationId;
    private UUID scoreId;

    private Instant createdAt;
    private Instant updatedAt;

}