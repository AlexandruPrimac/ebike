package be.kdg.springprojectebike.domain.test;

import be.kdg.springprojectebike.domain.test.enums.FunctionStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "functional_operation_tests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FunctionalOperationTest {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Enumerated(EnumType.STRING)
    private FunctionStatus status = FunctionStatus.NOT_CHECKED;

    @ManyToOne
    @JoinColumn(name = "functional_operations_id")
    private FunctionalOperation functionalOperation;

    @ManyToOne
    @JoinColumn(name = "test_uuid")
    private Test test;

}
