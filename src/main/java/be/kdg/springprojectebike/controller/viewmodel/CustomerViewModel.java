package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.user.Customer;

import java.time.Instant;
import java.util.UUID;

public record CustomerViewModel(
        UUID uuid,
        String username,
        String email,
        String firstName,
        String lastName,
        Instant createdAt,
        Instant updatedAt
) {
    public static CustomerViewModel from(Customer customer) {
        return new CustomerViewModel(
                customer.getUuid(),
                customer.getUsername(),
                customer.getEmail(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getCreatedAt(),
                customer.getUpdatedAt()
        );
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
