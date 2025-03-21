package be.kdg.springprojectebike.webapi.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class UserDTO {

    private UUID uuid;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String role;

}
