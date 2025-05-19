package be.kdg.springprojectebike.domain.bike;


import be.kdg.springprojectebike.domain.bike.enums.BatteryHealth;
import be.kdg.springprojectebike.domain.util.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "batteries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Battery extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private Double capacity;
    private Double maxCapacity;
    private Double Health;

    @Enumerated(EnumType.STRING)
    private BatteryHealth batteryHealth;
}
