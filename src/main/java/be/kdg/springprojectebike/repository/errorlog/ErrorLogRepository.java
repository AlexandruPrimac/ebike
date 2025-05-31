package be.kdg.springprojectebike.repository.errorlog;

import be.kdg.springprojectebike.webapi.dto.response.ErrorLogDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import be.kdg.springprojectebike.domain.errorlog.ErrorLog;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface ErrorLogRepository extends JpaRepository<ErrorLog, Long> {

    @Query("""
    SELECT e
    FROM ErrorLog e
    JOIN FETCH e.category
    """)
    List<ErrorLog> findAllWithCategory();

    @Query("""
    SELECT new be.kdg.springprojectebike.webapi.dto.response.ErrorLogDto(
        e.id,
        e.category.name,
        e.severity,
        e.errorCode,
        e.timestamp,
        e.resolved,
        e.resolutionTime
    )
    FROM ErrorLog e
""")
    List<ErrorLogDto> findAllProjected();

    @Query("""
        SELECT new be.kdg.springprojectebike.webapi.dto.response.ErrorLogDto(
            e.id,
            e.category.name,
            e.severity,
            e.errorCode,
            e.timestamp,
            e.resolved,
            e.resolutionTime
        )
        FROM ErrorLog e
        WHERE e.id = :id
    """)
    Optional<ErrorLogDto> findProjectedById(@Param("id") Long id);


    @Modifying
    @Transactional
    @Query("UPDATE ErrorLog e SET e.resolved = true WHERE e.resolved = false")
    void resolveAll();
}