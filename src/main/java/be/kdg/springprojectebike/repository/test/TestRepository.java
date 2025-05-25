package be.kdg.springprojectebike.repository.test;

import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.enums.TestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TestRepository extends JpaRepository<Test, UUID> {

    List<Test> findTestByCustomerBike(CustomerBike customerBike);

    @Query("SELECT t FROM Test t LEFT JOIN FETCH t.plannedTests WHERE t.customerBike.uuid = :bikeId")
    List<Test> findByBikeIdWithPlannedTests(@Param("bikeId") UUID bikeId);

    @Modifying
    @Query("UPDATE Test t SET t.technician = NULL WHERE t.technician.uuid = :id")
    void clearTechnicianReference(@Param("id") UUID id);
}
