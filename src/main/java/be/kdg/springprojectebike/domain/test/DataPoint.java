package be.kdg.springprojectebike.domain.test;

import be.kdg.springprojectebike.domain.test.enums.Unit;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "data_points")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DataPoint {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String name;

    private Double value;

    private Boolean boolValue;

    @Enumerated(EnumType.STRING)
    private Unit unit;

    @ManyToOne
    @JoinColumn(name = "data_frame_uuid", nullable = false)
    private DataFrame dataFrame;
}
