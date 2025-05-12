package be.kdg.springprojectebike.config.seeders;

import be.kdg.springprojectebike.domain.test.PlannedTest;
import be.kdg.springprojectebike.domain.test.enums.TestDuration;
import be.kdg.springprojectebike.repository.test.PlannedTestRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PlannedTestSeeder {
    private final PlannedTestRepository repo;

    @PostConstruct
    public void seed() {
        create("STRESS", "LONG");
        create("EFFICIENCY", "MEDIUM");
        create("MANUAL", "LONG");
        create("FAST", "SHORT");
    }

    private void create(String name, String duration) {
        if (repo.findAll().stream().noneMatch(p -> p.getTestName().equalsIgnoreCase(name))) {
            PlannedTest test = new PlannedTest();
            test.setTestName(name);
            test.setTestDuration(TestDuration.valueOf(duration));
            repo.save(test);
            log.info("Seeded PlannedTest: {}", name);
        }
    }
}