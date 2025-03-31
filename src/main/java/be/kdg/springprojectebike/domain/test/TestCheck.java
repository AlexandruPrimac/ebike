package be.kdg.springprojectebike.domain.test;

import jakarta.persistence.*;
import lombok.*;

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

    @Column(nullable = false)
    private Boolean isDone = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_id", nullable = false)
    private Test test;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "check_id", nullable = false)
    private Check check;

    private String notes;

    public TestCheck(Test test, Check check) {
        this.test = test;
        this.check = check;
    }
}