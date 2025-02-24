package be.kdg.springprojectebike.domain.test;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "test_checks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TestCheck {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @ManyToOne
    @JoinColumn(name = "test_uuid")
    private Test test;

    @ManyToOne
    @JoinColumn(name = "check_uuid")
    private Check check;
}
