package be.kdg.springprojectebike.webapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TechnicianDTO {
    @Size(min = 3, message = "Username must be at least 3 characters long")
    private String username;

    @Email(message = "Invalid email format")
    private String email;
    private String password;
}

