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

    private String bikeName;

    @Column(unique = true)
    private int frameNumber;

    @Enumerated(EnumType.STRING)
    private BikeSize bikeSize;

    private double odometerReading;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "battery_id", unique = true)
    private Battery battery;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
}
