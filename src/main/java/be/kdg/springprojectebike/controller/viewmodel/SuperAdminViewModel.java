package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.user.Admin;
import be.kdg.springprojectebike.domain.user.SuperAdmin;

import java.time.Instant;
import java.util.UUID;

public record SuperAdminViewModel(
        UUID uuid,
        String username,
        String email,
        String firstName,
        String lastName,
        Instant createdAt,
        Instant updatedAt
) {
    public static SuperAdminViewModel from(SuperAdmin superAdmin) {
        return new SuperAdminViewModel(
                superAdmin.getUuid(),
                superAdmin.getUsername(),
                superAdmin.getEmail(),
                superAdmin.getFirstName(),
                superAdmin.getLastName(),
                superAdmin.getCreatedAt(),
                superAdmin.getUpdatedAt()
        );
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
