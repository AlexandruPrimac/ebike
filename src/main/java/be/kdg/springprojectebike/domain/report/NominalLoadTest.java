package be.kdg.springprojectebike.domain.report;

import be.kdg.springprojectebike.domain.report.base.TestBase;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "nominal_load_test")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class NominalLoadTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(cascade = CascadeType.PERSIST)
    private TestBase continuousLoad;

    @OneToOne(cascade = CascadeType.PERSIST)
    private TestBase temperatureIncrease;

    private Integer score;
}
