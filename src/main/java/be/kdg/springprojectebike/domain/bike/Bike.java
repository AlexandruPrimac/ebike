package be.kdg.springprojectebike.domain.bike;

import be.kdg.springprojectebike.domain.bike.enums.DriveType;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.domain.user.User;
import be.kdg.springprojectebike.domain.util.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "bikes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bike extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String brandName;
    private String modelName;

    @Enumerated(EnumType.STRING)
    private DriveType driveType;

    @ManyToOne
    @JoinColumn(name = "motor_id")
    private Motor motor;

    @ManyToOne
    @JoinColumn(name = "gear_system_id")
    private GearSystem gearSystem;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User createdBy;

}
