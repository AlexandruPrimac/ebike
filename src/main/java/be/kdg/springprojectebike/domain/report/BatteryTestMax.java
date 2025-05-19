package be.kdg.springprojectebike.domain.report;

import be.kdg.springprojectebike.domain.report.base.TestBase;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "battery_test_max")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class BatteryTestMax {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(cascade = CascadeType.PERSIST)
    private TestBase availableCapacity;

    @OneToOne(cascade = CascadeType.PERSIST)
    private TestBase batteryHealth;

    private Integer score;

    @ManyToOne
    @JoinColumn(name = "report_uuid")
    private Report report;
}
