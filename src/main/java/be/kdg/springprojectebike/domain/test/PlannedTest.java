package be.kdg.springprojectebike.domain.test;

import be.kdg.springprojectebike.domain.test.enums.TestDuration;
import be.kdg.springprojectebike.domain.test.enums.TestType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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

    @Enumerated(EnumType.STRING)
    private TestType testType;

    @Enumerated(EnumType.STRING)
    private TestDuration testDuration;

    @ManyToOne
    @JoinColumn(name = "test_uuid")
    private Test test;
}
