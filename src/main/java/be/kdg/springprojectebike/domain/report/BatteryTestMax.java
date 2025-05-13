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

    @ManyToOne
    private TestBase availableCapacity;

    @ManyToOne
    private TestBase batteryHealth;

    private Integer score;
}
