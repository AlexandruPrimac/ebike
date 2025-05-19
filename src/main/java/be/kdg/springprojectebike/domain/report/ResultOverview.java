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

    @OneToOne(cascade = CascadeType.PERSIST)
    private OverviewBase motorPowerMax;

    @OneToOne(cascade = CascadeType.PERSIST)
    private OverviewBase motorTorqueMax;

    @OneToOne(cascade = CascadeType.PERSIST)
    private OverviewBase assistPower;

    @OneToOne(cascade = CascadeType.PERSIST)
    private OverviewBase wheelPowerMax;

    private Integer score;
}
