package be.kdg.springprojectebike.repository.test;

import be.kdg.springprojectebike.domain.test.DataPoint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DataPointRepository extends JpaRepository<DataPoint, UUID> {
    List<DataPoint> findByDataFrameUuid(UUID dataFrameUuid);
}
