package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.user.Technician;

import java.time.Instant;
import java.util.UUID;

public record TechnicianViewModel(
        UUID uuid,
        String username,
        String email,
        String firstName,
        String lastName,
        Instant createdAt,
        Instant updatedAt
) {
    public static TechnicianViewModel from(Technician technician) {
        if (technician == null) {
            return null;
        }

        return new TechnicianViewModel(
                technician.getUuid(),
                technician.getUsername(),
                technician.getEmail(),
                technician.getFirstName(),
                technician.getLastName(),
                technician.getCreatedAt(),
                technician.getUpdatedAt()
        );
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
