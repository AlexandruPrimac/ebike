package be.kdg.springprojectebike.config.seeders;

import be.kdg.springprojectebike.domain.test.Check;
import be.kdg.springprojectebike.repository.test.CheckRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class CheckSeeder {
    private final CheckRepository repo;

    @PostConstruct
    public void seed() {
        create("Roller torque", "Roller torque is sufficient");
        create("Belt connection", "Belt connection is properly tensioned");
        create("Data network", "Bike's data network connection is working");
        create("Wheels secured", "Wheels are secured");
        create("Tire pressure", "Tire pressure is optimal");
    }

    private void create(String name, String desc) {
        if (repo.findAll().stream().noneMatch(c -> c.getName().equalsIgnoreCase(name))) {
            Check check = new Check();
            check.setName(name);
            check.setDescription(desc);
            repo.save(check);
            log.info("Seeded Check: {}", name);
        }
    }
}