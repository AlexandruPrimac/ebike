package be.kdg.springprojectebike.domain.test;

import be.kdg.springprojectebike.domain.report.Report;
import be.kdg.springprojectebike.domain.test.enums.PlannedTestStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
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

    private UUID apiTestUuid;

    @ManyToOne
    @JoinColumn(name = "test_uuid")
    private Test test;

    @ManyToOne
    @JoinColumn(name = "planned_test_uuid")
    private PlannedTest plannedTest;

    @OneToOne(mappedBy = "testPlannedTest", cascade = CascadeType.ALL)
    private Report report;

    @Enumerated(EnumType.STRING)
    private PlannedTestStatus status;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "testPlannedTest")
    private List<DataFrame> dataFrames;

    public TestPlannedTest(Test test, PlannedTest plannedTest, PlannedTestStatus status) {
        this.test = test;
        this.plannedTest = plannedTest;
        this.status = status;
    }
}
