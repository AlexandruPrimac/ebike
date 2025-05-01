package be.kdg.springprojectebike.config.seeders;

import be.kdg.springprojectebike.domain.errorlog.ErrorCategory;
import be.kdg.springprojectebike.repository.errorlog.ErrorCategoryRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ErrorCategorySeeder {

    private final ErrorCategoryRepository categoryRepository;

    @PostConstruct
    public void seedCategories() {
        createIfMissing("Hardware");
        createIfMissing("Software");
        createIfMissing("Network");
        createIfMissing("Sensor");
        createIfMissing("Firmware");
    }

    private void createIfMissing(String name) {
        boolean exists = categoryRepository.existsByNameIgnoreCase(name);
        if (!exists) {
            ErrorCategory category = new ErrorCategory();
            category.setName(name);
            categoryRepository.save(category);
        }
    }
}