package be.kdg.springprojectebike.domain.test;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "data_frames")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DataFrame {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private Instant timestamp;

    @OneToMany(mappedBy = "dataFrame", cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    private List<DataPoint> dataPoints;

    @ManyToOne
    @JoinColumn(name = "test_planed_test_uuid")
    private TestPlannedTest testPlannedTest;
}
