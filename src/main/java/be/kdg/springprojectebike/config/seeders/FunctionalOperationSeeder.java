package be.kdg.springprojectebike.config.seeders;

import be.kdg.springprojectebike.domain.test.FunctionalOperation;
import be.kdg.springprojectebike.repository.test.FunctionalOperationRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class FunctionalOperationSeeder {

    private final FunctionalOperationRepository functionalOperationRepository;

    @PostConstruct
    public void seedFunctionOperations() {
        createIfMissing("Rear Light");
        createIfMissing("Headlight");
        createIfMissing("Gear System");
        createIfMissing("Display");
        createIfMissing("Phone Holder");
        createIfMissing("Hub Shifting");
        createIfMissing("Front Light");
        createIfMissing("Handlebar Control");
        createIfMissing("Seatpost Operation");

        log.info("Function operations seeding completed");
    }

    private void createIfMissing(String name) {
        boolean exists = functionalOperationRepository.existsByNameIgnoreCase(name);
        if (!exists) {
            FunctionalOperation operation = new FunctionalOperation();
            operation.setName(name);
            functionalOperationRepository.save(operation);
            log.debug("Created function operation: {}", name);
        }
    }
}