package be.kdg.springprojectebike.repository.test;

import be.kdg.springprojectebike.domain.test.DataFrame;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

/**
 * DataFrame access plus an aggregation query for visualisation.
 */
public interface DataFrameRepository extends JpaRepository<DataFrame, UUID> {

    /* ── bucket-level aggregation used by the chart ───────────────── */
    @Query(value = """
        SELECT bucket,
               AVG(value) FILTER (WHERE name = 'battery_voltage') AS batteryVoltage,
               AVG(value) FILTER (WHERE name = 'battery_current') AS batteryCurrent,
               AVG(value) FILTER (WHERE name = 'motor_power')     AS motorPower,
               AVG(value) FILTER (WHERE name = 'speed')           AS speed
        FROM (
            SELECT  date_trunc('second', df.timestamp) -
                    (extract(epoch FROM df.timestamp)::int % :bucket) * interval '1 second'
                    AS bucket,
                    dp.name,
                    dp.value
            FROM data_frames  df
            JOIN data_points  dp  ON dp.data_frame_uuid = df.uuid
            WHERE df.test_planed_test_uuid = :testId
        ) AS points
        GROUP BY bucket
        ORDER BY bucket
        """, nativeQuery = true)
    List<Object[]> fetchAggregated(@Param("testId") UUID testId,
                                   @Param("bucket") long bucketSeconds);

    /* ── simple finder other parts of the app may rely on ─────────── */
    List<DataFrame> findByUuid(UUID uuid);
}
