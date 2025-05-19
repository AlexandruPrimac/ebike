package be.kdg.springprojectebike.config.seeders;

import be.kdg.springprojectebike.domain.bike.Motor;
import be.kdg.springprojectebike.repository.bike.MotorRepository;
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
public class MotorSeeder {

    private final MotorRepository motorRepository;
    @Getter
    private final List<Motor> seededMotors = new ArrayList<>();

    @PostConstruct
    public void seed() {
        if (!motorRepository.findAll().isEmpty()) {
            log.info("Motors already seeded, skipping.");
            return;
        }

        seededMotors.clear();
        seededMotors.add(create("Bosch Performance Line", 25, 340, 250, 250, 65, 100)); //change the maxWheelPwer
        seededMotors.add(create("Shimano STEPS E6100", 25, 300, 250, 250, 60, 90));
        seededMotors.add(create("Brose Drive T", 25, 320, 250, 250, 70,80));
        seededMotors.add(create("Yamaha PWseries ST", 25, 360, 250, 250, 70, 70));
    }

    private Motor create(String type, int maxAssist, int maxSupport, int maxPower, int nominalPower, int torque, int maxWheelPower) {
        Motor motor = new Motor();
        motor.setMotorType(type);
        motor.setMaxAssistance(maxAssist);
        motor.setMaxSupport(maxSupport);
        motor.setMaxMotorPower(maxPower);
        motor.setNominalMotorPower(nominalPower);
        motor.setMotorTorque(torque);
        motor.setMaxWheelPower(maxWheelPower);
        motorRepository.save(motor);
        log.info("Seeded Motor: {}", type);
        return motor;
    }

}