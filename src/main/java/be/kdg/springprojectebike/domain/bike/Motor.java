package be.kdg.springprojectebike.domain.bike;

import be.kdg.springprojectebike.domain.util.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "motors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Motor extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String motorType;
    private Integer maxAssistance;
    private Integer maxMotorPower;
    private Integer nominalMotorPower;
    private Integer motorTorque;

}
