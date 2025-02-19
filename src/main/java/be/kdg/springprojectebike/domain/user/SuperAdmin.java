package be.kdg.springprojectebike.domain.user;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "super_admins")
@Getter
@Setter
@AllArgsConstructor
public class SuperAdmin extends User {

}