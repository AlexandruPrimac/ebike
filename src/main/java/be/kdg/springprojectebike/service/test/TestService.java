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
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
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

    public Optional<Test> findTestByUuid(UUID uuid) {
        return testRepository.findById(uuid);
    }

    @Transactional
    public Test getTestById(UUID id) {
        Test test = testRepository.findByIdWithCheckList(id)
                .orElseThrow(() -> new IllegalArgumentException("Test not found"));

        // Force Hibernate to initialize the lazy collection
        test.getCheckList().size();  // This triggers the loading of the lazy collection

        return test;
    }
}
