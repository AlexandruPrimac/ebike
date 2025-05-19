package be.kdg.springprojectebike.config.seeders;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class MasterSeeder {

    private final MotorSeeder motorSeeder;
    private final BatterySeeder batterySeeder;
    private final GearSystemSeeder gearSystemSeeder;
    private final UserSeeder userSeeder;
    private final BikeSeeder bikeSeeder;
    private final CustomerBikeSeeder customerBikeSeeder;

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void seedEverything() {
        userSeeder.seed();
        motorSeeder.seed();
        gearSystemSeeder.seed();
        batterySeeder.seed();
        bikeSeeder.seed();
        customerBikeSeeder.seed();
    }
}
