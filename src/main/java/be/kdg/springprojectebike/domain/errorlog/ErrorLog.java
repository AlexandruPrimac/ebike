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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private ErrorCategory category;


    @Enumerated(EnumType.STRING)
    private Severity severity;

    private String errorCode;
    @Lob
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    private LocalDateTime timestamp;
    private String testBenchId;

    private boolean resolved = false;
    private LocalDateTime resolutionTime;
}
