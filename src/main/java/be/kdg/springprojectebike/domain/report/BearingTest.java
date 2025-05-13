package be.kdg.springprojectebike.domain.report;

import be.kdg.springprojectebike.domain.report.base.Bearing;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "bearing_test")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class BearingTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "axle_bearing_id")
    private Bearing axles;

    @ManyToOne
    @JoinColumn(name = "motor_bearing_id")
    private Bearing motor;

    private Integer score;
}
