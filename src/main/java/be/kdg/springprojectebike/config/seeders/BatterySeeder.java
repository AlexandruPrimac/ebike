package be.kdg.springprojectebike.config.seeders;

import be.kdg.springprojectebike.domain.bike.Battery;
import be.kdg.springprojectebike.domain.bike.enums.BatteryHealth;
import be.kdg.springprojectebike.repository.bike.BatteryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class BatterySeeder {

    private final BatteryRepository batteryRepository;

    @Transactional
    public void seed() {
        List<Battery> batteries = batteryRepository.findAll();

        if(!batteries.isEmpty()) {
            log.info("Batteries already seeded, skipping.");
        return;
        }

        create(500.0, 500.0, 100.0, BatteryHealth.EXCELLENT);
        create(450.0, 450.0, 85.0, BatteryHealth.GOOD);
        create(400.0, 400.0, 60.0, BatteryHealth.FAIR);
        create(350.0, 350.0, 40.0, BatteryHealth.POOR);
        create(300.0, 300.0, 25.0, BatteryHealth.POOR);
    }

    private void create(Double capacity, Double maxCapacity, Double health, BatteryHealth batteryHealth) {
        Battery battery = new Battery();
        battery.setCapacity(capacity);
        battery.setMaxCapacity(maxCapacity);
        battery.setHealth(health);
        battery.setBatteryHealth(batteryHealth);

        batteryRepository.save(battery);
        log.info("Seeded battery with capacity: {}Wh and health: {}%", capacity, health);
    }

    public List<Battery> getSeededBatteries() {
        return batteryRepository.findAll();
    }
}