package be.kdg.springprojectebike.api.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerDTO {

    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String password;

}
