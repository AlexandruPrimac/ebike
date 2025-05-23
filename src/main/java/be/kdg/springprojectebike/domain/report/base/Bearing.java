package be.kdg.springprojectebike.domain.report.base;

import be.kdg.springprojectebike.domain.report.enums.BearingEnum;
import be.kdg.springprojectebike.domain.report.enums.ResultStatus;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Bearing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private BearingEnum part;

    @Enumerated(EnumType.STRING)
    private ResultStatus status;

}
