package be.kdg.springprojectebike.repository.report;

import be.kdg.springprojectebike.domain.report.NominalLoadTest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NominalLoadTestRepository extends JpaRepository<NominalLoadTest, Long> {
}
