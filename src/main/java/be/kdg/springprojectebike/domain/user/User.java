package be.kdg.springprojectebike.domain.user;

import be.kdg.springprojectebike.domain.util.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;


@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "user_type")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public abstract class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String username;
    private String email;
    private String password;

    private String firstName;
    private String lastName;

    public String getRole(){
        return "USER";
    }
}
