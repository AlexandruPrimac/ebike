package be.kdg.springprojectebike.domain.bike;


import be.kdg.springprojectebike.domain.bike.enums.BikeSize;
import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.domain.util.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;


@Entity
@Table(name = "customer_bikes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerBike extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID uuid;

    @Builder.Default
    private String bikeName = "NewBike";

    @Column(unique = true)
    private String frameNumber;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private BikeSize bikeSize = BikeSize.UNKNOWN;

    @Builder.Default
    private double odometerReading = 0.0;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "battery_id", unique = true)
    private Battery battery;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "bike_id")
    private Bike bike;
}
