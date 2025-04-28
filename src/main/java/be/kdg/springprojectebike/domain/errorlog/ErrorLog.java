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

    private String category; // Example: Hardware, Software, Network
    private String severity; // Example: Critical, Warning, Info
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
