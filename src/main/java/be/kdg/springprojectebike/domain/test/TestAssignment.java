package be.kdg.springprojectebike.domain.test;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "test_assignments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TestAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @ManyToOne
    @JoinColumn(name = "test_uuid")
    private Test test;

    @OneToOne
    @JoinColumn(name = "test_definition_uuid")
    private TestDefinition testDefinition;


}
