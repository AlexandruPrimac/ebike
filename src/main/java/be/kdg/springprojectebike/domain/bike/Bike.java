package be.kdg.springprojectebike.domain.bike;

import be.kdg.springprojectebike.domain.bike.enums.DriveType;
import be.kdg.springprojectebike.domain.util.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "bikes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Bike extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String brandName;
    private String modelName;

    @Enumerated(EnumType.STRING)
    private DriveType driveType;

    @OneToOne
    @JoinColumn(name = "motor_id")
    private Motor motor;

    @OneToOne
    @JoinColumn(name = "gear_system_id")
    private GearSystem gearSystem;
}
