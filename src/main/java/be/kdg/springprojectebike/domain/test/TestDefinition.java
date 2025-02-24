package be.kdg.springprojectebike.domain.test;

import be.kdg.springprojectebike.domain.test.enums.TestDuration;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "test_definitions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TestDefinition {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String name;

    @Enumerated(EnumType.STRING)
    private TestDuration testDuration;

}
