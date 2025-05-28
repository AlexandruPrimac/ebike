package be.kdg.springprojectebike.config.seeders;

import be.kdg.springprojectebike.domain.test.VisualInspection;
import be.kdg.springprojectebike.repository.test.VisualInspectionRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class VisualInspectionSeeder {
    private final VisualInspectionRepository visualInspectionRepository;

    @PostConstruct
    public void seedVisualInspections() {
        createIfMissing("Tires");
        createIfMissing("Bell");
        createIfMissing("Electrical Cabling");
        createIfMissing("Frame / Fork");
        createIfMissing("Handlebar");
        createIfMissing("Chain / Belt");
        createIfMissing("Pedals");
        createIfMissing("Reflectors");
        createIfMissing("Brakes Left");
        createIfMissing("Brakes Right");
        createIfMissing("Brake Cables");
        createIfMissing("Shift Cables");
        createIfMissing("Mudguards");
        createIfMissing("Kickstand");
        createIfMissing("Front Sprocket");
        createIfMissing("Rear Sprocket");
        createIfMissing("Crankset");
        createIfMissing("Wheels, Spokes");
        createIfMissing("Front Suspension");
        createIfMissing("Rear Suspension");

        log.info("Visual inspection items seeded successfully");
    }

    private void createIfMissing(String name) {
        boolean exists = visualInspectionRepository.existsByNameIgnoreCase(name);
        if (!exists) {
            VisualInspection inspection = new VisualInspection();
            inspection.setName(name);
            visualInspectionRepository.save(inspection);
            log.debug("Created visual inspection item: {}", name);
        }
    }
}