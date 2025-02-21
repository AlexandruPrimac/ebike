package be.kdg.springprojectebike.domain.test;


import be.kdg.springprojectebike.domain.test.enums.ConditionStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;


@Entity
@Table(name = "functional_operations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FunctionalOperation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String name;

    private ConditionStatus status;

    private String remarks;

    @ManyToOne
    @JoinColumn(name = "test_uuid")
    private Test test;
}
