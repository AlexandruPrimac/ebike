package be.kdg.springprojectebike.domain.report;

import be.kdg.springprojectebike.domain.test.Score;
import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import be.kdg.springprojectebike.domain.util.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "report")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Report extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(name = "qr_code")
    private String qrCodeFilePath;

    @ManyToOne
    @JoinColumn(name = "score_uuid")
    private Score score;

    @ManyToOne
    @JoinColumn(name = "bearing_test_id")
    private BearingTest bearingTest;

    @ManyToOne
    @JoinColumn(name = "nominal_load_test_id")
    private NominalLoadTest nominalLoadTest;

    @ManyToOne
    @JoinColumn(name = "battery_max_test_id")
    private BatteryTestMax batteryTestMax;

    @ManyToOne
    @JoinColumn(name = "result_overview_id")
    private ResultOverview resultOverview;

    @OneToOne
    @JoinColumn(name = "test_planned_test_uuid")
    private TestPlannedTest testPlannedTest;
}
