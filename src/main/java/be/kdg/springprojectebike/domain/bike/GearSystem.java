package be.kdg.springprojectebike.domain.bike;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "gear_systems")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GearSystem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String gearName;
    private String gearType;
    private Integer frontGears;
    private Integer backGears;

    @OneToMany(mappedBy = "gearSystem", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Bike> bikes = new ArrayList<>();



    public Integer getTotalGears(){
        return frontGears * backGears;
    }

}
