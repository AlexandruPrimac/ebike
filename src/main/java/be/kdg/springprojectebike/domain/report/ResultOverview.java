package be.kdg.springprojectebike.domain.report;

import be.kdg.springprojectebike.domain.report.base.OverviewBase;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "result_overView")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ResultOverview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "motor_power_max_id")
    private OverviewBase motorPowerMax;

    @ManyToOne
    @JoinColumn(name = "motor_torque_max_id")
    private OverviewBase motorTorqueMax;

    @ManyToOne
    @JoinColumn(name = "assist_power_id")
    private OverviewBase assistPower;

    @ManyToOne
    @JoinColumn(name = "wheel_power_max_id")
    private OverviewBase wheelPowerMax;

    private Integer score;
}
