package be.kdg.springprojectebike.domain.user;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "technicians")
@Getter
@Setter
@AllArgsConstructor
@ToString
public class Technician extends User {

    @Override
    public String getRole() {
        return "TECHNICIAN";
    }

    public String setRole() {
        return "ADMIN";
    }
}