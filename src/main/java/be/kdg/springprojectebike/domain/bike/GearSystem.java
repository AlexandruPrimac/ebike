package be.kdg.springprojectebike.domain.bike;

import be.kdg.springprojectebike.domain.util.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "gear_systems")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GearSystem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String gearName;
    private String gearType;
    private Integer frontGears;
    private Integer backGears;

    public Integer getTotalGears(){
        return frontGears * backGears;
    }
}
