package be.kdg.springprojectebike.domain.report.base;

import be.kdg.springprojectebike.domain.report.enums.TestTypes;
import be.kdg.springprojectebike.domain.test.enums.Unit;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "overview_base")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class OverviewBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TestTypes test;

    private double result;

    private double deviation;

    @Enumerated(EnumType.STRING)
    private Unit unit;

}
