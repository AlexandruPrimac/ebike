package be.kdg.springprojectebike.config.seeders;

import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.bike.GearSystem;
import be.kdg.springprojectebike.domain.bike.Motor;
import be.kdg.springprojectebike.domain.bike.enums.DriveType;
import be.kdg.springprojectebike.repository.bike.BikeRepository;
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
public class BikeSeeder {

    private final BikeRepository bikeRepository;
    private final MotorSeeder motorSeeder;
    private final GearSystemSeeder gearSystemSeeder;

    @Transactional
    public void seed() {
        List<Motor> motors = motorSeeder.getSeededMotors();
        List<GearSystem> gearSystems = gearSystemSeeder.getSeededGearSystems();

        if (motors.size() < 4 || gearSystems.size() < 4) {
            log.warn("Not enough seeded motors or gear systems to seed bikes.");
            return;
        }

        create("Trek", "Allant+ 7", DriveType.CHAIN, motors.get(0), gearSystems.get(0));
        create("Specialized", "Turbo Vado 4.0", DriveType.BELT, motors.get(1), gearSystems.get(1));
        create("Canyon", "Pathlite:ON 7", DriveType.CHAIN, motors.get(2), gearSystems.get(2));
        create("Haibike", "Trekking 6", DriveType.BELT, motors.get(3), gearSystems.get(3));
    }

    private void create(String brand, String model, DriveType driveType, Motor motor, GearSystem gearSystem) {
        Bike bike = new Bike();
        bike.setBrandName(brand);
        bike.setModelName(model);
        bike.setDriveType(driveType);
        bike.setMotor(motor);
        bike.setGearSystem(gearSystem);
        bikeRepository.save(bike);
        log.info("Seeded bike: {} {}", brand, model);
    }

    public List<Bike> getSeededBikes() {
        return bikeRepository.findAll();
    }
}
