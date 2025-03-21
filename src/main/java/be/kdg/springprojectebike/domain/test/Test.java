package be.kdg.springprojectebike.domain.test;

import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.location.Location;
import be.kdg.springprojectebike.domain.test.enums.TestStatus;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.domain.util.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Test extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(name = "qr_code")
    private String qrCodeFilePath;

    @Enumerated(EnumType.STRING)
    private TestStatus testStatus;

    @ManyToOne
    @JoinColumn(name = "customer_bike_uuid")
    private CustomerBike customerBike;

    //Not sure if im adding User or Technician here :)
    @ManyToOne
    @JoinColumn(name = "technician_uuid")
    private Technician technician;

    @ManyToOne
    @JoinColumn(name = "score_uuid")
    private Score score;

    @ManyToOne
    @JoinColumn(name = "location_uuid")
    private Location location;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "test")
    private List<Check> checkList;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "test")
    private List<DataFrame> dataFrames;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "test")
    private List<VisualInspection> visualInspections;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "test")
    private List<FunctionalOperation> functionalOperations;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "test")
    private List<PlannedTest> plannedTests;
}
