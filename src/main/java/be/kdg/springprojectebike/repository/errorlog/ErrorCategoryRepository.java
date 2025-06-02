package be.kdg.springprojectebike.repository.errorlog;

import be.kdg.springprojectebike.domain.errorlog.ErrorCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ErrorCategoryRepository extends JpaRepository<ErrorCategory, Long> {
    Optional<ErrorCategory> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);
}