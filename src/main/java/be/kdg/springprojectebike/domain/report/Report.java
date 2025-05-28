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

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "score_uuid")
    private Score score;

    @OneToOne(cascade = CascadeType.PERSIST)
    private BearingTest bearingTest;

    @OneToOne(cascade = CascadeType.PERSIST)
    private NominalLoadTest nominalLoadTest;

    @OneToOne(cascade = CascadeType.PERSIST)
    private BatteryTestMax batteryTestMax;

    @OneToOne(cascade = CascadeType.PERSIST)
    private ResultOverview resultOverview;

    @OneToOne
    @JoinColumn(name = "test_planned_test_uuid")
    private TestPlannedTest testPlannedTest;
}
