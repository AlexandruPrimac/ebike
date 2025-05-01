package be.kdg.springprojectebike.repository.errorlog;

import be.kdg.springprojectebike.domain.errorlog.ErrorLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ErrorLogRepository extends JpaRepository<ErrorLog, Long> {

    List<ErrorLog> findBySeverity(String severity);

    List<ErrorLog> findByTestBenchId(String testBenchId);

    List<ErrorLog> findByTimestampBetween(LocalDateTime start, LocalDateTime end);
}
