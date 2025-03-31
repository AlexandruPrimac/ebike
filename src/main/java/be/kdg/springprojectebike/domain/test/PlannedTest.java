package be.kdg.springprojectebike.domain.test;

import be.kdg.springprojectebike.domain.test.enums.TestDuration;
import be.kdg.springprojectebike.domain.test.enums.TestType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "planned_tests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PlannedTest {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String testName;

    @Enumerated(EnumType.STRING)
    private TestDuration testDuration;

    @OneToMany(mappedBy = "plannedTest")
    private List<TestPlannedTest> tests;
}
