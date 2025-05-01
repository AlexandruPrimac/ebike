package be.kdg.springprojectebike.repository.errorlog;

import be.kdg.springprojectebike.domain.errorlog.ErrorCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ErrorCategoryRepository extends JpaRepository<ErrorCategory, Long> {
    boolean existsByNameIgnoreCase(String name);
}