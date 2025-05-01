package be.kdg.springprojectebike.repository.test;

import be.kdg.springprojectebike.domain.test.DataFrame;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DataFrameRepository extends JpaRepository<DataFrame, UUID> {
    List<DataFrame> findByUuid(UUID testUuid);
}