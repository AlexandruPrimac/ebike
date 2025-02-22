package be.kdg.springprojectebike.domain.user;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "customers")
@Getter
@Setter
@AllArgsConstructor
public class Customer extends User {

    @Override
    public String getRole() {
        return "CUSTOMER";
    }
}
