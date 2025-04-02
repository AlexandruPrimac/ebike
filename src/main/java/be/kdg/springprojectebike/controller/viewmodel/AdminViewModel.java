package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.user.Admin;

import java.time.Instant;
import java.util.UUID;

public record AdminViewModel(
        UUID uuid,
        String username,
        String email,
        String firstName,
        String lastName,
        Instant createdAt,
        Instant updatedAt
) {
    public static AdminViewModel from(Admin admin) {
        return new AdminViewModel(
                admin.getUuid(),
                admin.getUsername(),
                admin.getEmail(),
                admin.getFirstName(),
                admin.getLastName(),
                admin.getCreatedAt(),
                admin.getUpdatedAt()
        );
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
