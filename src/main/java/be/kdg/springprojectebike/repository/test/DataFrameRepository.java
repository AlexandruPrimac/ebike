package be.kdg.springprojectebike.repository.test;

import be.kdg.springprojectebike.domain.test.DataFrame;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

/**
 * Data-frame access plus a bucket-level aggregation used by the chart.
 */
public interface DataFrameRepository extends JpaRepository<DataFrame, UUID> {

    /* ── aggregation query ───────────────────────────────────────── */
    @Query(value = """
        SELECT bucket,
               COALESCE(AVG(value) FILTER (WHERE dp.name = 'battery_voltage'), 0) AS batteryVoltage,
               COALESCE(AVG(value) FILTER (WHERE dp.name = 'battery_current'), 0) AS batteryCurrent,
               COALESCE(AVG(value) FILTER (WHERE dp.name = 'motor_power')    , 0) AS motorPower,
               COALESCE(AVG(value) FILTER (WHERE dp.name = 'speed')          , 0) AS speed
        FROM (
            SELECT  date_trunc('second', df.timestamp) -
                    (extract(epoch FROM df.timestamp)::int % :bucket) * interval '1 second'
                    AS bucket,
                    dp.name,
                    dp.value
            FROM data_frames  df
            JOIN data_points  dp  ON dp.data_frame_uuid = df.uuid
            /* real column name has ONE ’n’ */
            WHERE df.test_planed_test_uuid = :testId
        ) AS points
        GROUP BY bucket
        ORDER BY bucket
        """, nativeQuery = true)
    List<Object[]> fetchAggregated(@Param("testId") UUID testId,
                                   @Param("bucket") long bucketSeconds);
}
