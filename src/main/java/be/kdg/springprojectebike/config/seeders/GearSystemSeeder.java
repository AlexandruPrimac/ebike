package be.kdg.springprojectebike.config.seeders;

import be.kdg.springprojectebike.domain.bike.GearSystem;
import be.kdg.springprojectebike.repository.bike.GearSystemRepository;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class GearSystemSeeder {

    private final GearSystemRepository gearSystemRepository;
    @Getter
    private final List<GearSystem> seededGearSystems = new ArrayList<>();

    @PostConstruct
    public void seed() {
        if (!gearSystemRepository.findAll().isEmpty()) {
            log.info("GearSystems already seeded, skipping.");
            return;
        }

        seededGearSystems.clear();
        seededGearSystems.add(create("Shimano Nexus 7", "Internal Hub", 1, 7));
        seededGearSystems.add(create("Shimano Deore XT", "Derailleur", 3, 10));
        seededGearSystems.add(create("Enviolo Trekking", "CVT (Continuous Variable)", 1, 1));
        seededGearSystems.add(create("SRAM GX Eagle", "Derailleur", 1, 12));
    }

    private GearSystem create(String name, String type, int front, int back) {
        GearSystem gs = new GearSystem();
        gs.setGearName(name);
        gs.setGearType(type);
        gs.setFrontGears(front);
        gs.setBackGears(back);
        gearSystemRepository.save(gs);
        log.info("Seeded GearSystem: {}", name);
        return gs;
    }

}