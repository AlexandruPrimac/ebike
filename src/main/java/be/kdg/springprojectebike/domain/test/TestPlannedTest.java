package be.kdg.springprojectebike.domain.test;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "test_planned_tests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TestPlannedTest {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @ManyToOne
    @JoinColumn(name = "test_uuid")
    private Test test;

    @ManyToOne
    @JoinColumn(name = "planned_test_uuid")
    private PlannedTest plannedTest;

    private boolean testCompleted = false;

    public TestPlannedTest(Test test, PlannedTest plannedTest) {
        this.test = test;
        this.plannedTest = plannedTest;
    }
}
