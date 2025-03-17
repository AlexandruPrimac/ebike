package be.kdg.springprojectebike.service.test;

import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.enums.TestStatus;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.repository.test.TestRepository;
import be.kdg.springprojectebike.repository.user.TechnicianRepository;
import be.kdg.springprojectebike.repository.bike.CustomerBikeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TestService {
    private final TestRepository testRepository;
    private final TechnicianRepository technicianRepository;
    private final CustomerBikeRepository customerBikeRepository;

    public Test createTest(UUID technicianId, UUID bikeId) {
        Technician technician = technicianRepository.findById(technicianId)
                .orElseThrow(() -> new IllegalArgumentException("Technician not found")); //usernotfoundexeption
        CustomerBike bike = customerBikeRepository.findById(bikeId)
                .orElseThrow(() -> new IllegalArgumentException("Bike not found"));

        Test test = new Test();
        test.setTechnician(technician);
        test.setCustomerBike(bike);
        test.setTestStatus(TestStatus.NOT_STARTED);

        return testRepository.save(test);
    }
}
