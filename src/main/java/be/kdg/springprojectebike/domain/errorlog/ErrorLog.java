package be.kdg.springprojectebike.domain.errorlog;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class ErrorLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private ErrorCategory category;

    @Enumerated(EnumType.STRING)
    private Severity severity;

    private String errorCode;
    private String description;
    private String troubleshootingSteps;
    private LocalDateTime timestamp;
    private String testBenchId;
    //could add later:
    //boolean isResolved;
    //Admin resolvedBy;
    //timestamp resolutionTime;
}
