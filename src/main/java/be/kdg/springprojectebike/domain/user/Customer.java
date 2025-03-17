package be.kdg.springprojectebike.domain.user;

import be.kdg.springprojectebike.domain.bike.CustomerBike;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer extends User {

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CustomerBike> customerBikeList;

    @Override
    public String getRole() {
        return "CUSTOMER";
    }
}
