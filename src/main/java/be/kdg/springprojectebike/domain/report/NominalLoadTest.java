package be.kdg.springprojectebike.domain.report;

import be.kdg.springprojectebike.domain.report.base.TestBase;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "bearing_test")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class NominalLoadTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private TestBase continuousLoad;

    @ManyToOne
    private TestBase temperatureIncrease;

    private Integer score;
}
