package be.kdg.springprojectebike.domain.test;

import be.kdg.springprojectebike.domain.test.enums.ConditionStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "visual_inspection_tests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VisualInspectionTest {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @ManyToOne
    @JoinColumn(name = "visual_inspection_id")
    private VisualInspection visualInspection;

    @ManyToOne
    @JoinColumn(name = "test_uuid")
    private Test test;

    @Enumerated(EnumType.STRING)
    private ConditionStatus status = ConditionStatus.NOT_CHECKED;

    private String remarks;
}