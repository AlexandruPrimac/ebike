package be.kdg.springprojectebike.service.test;

import be.kdg.springprojectebike.exceptions.NotFoundException;
import be.kdg.springprojectebike.service.util.QRCodeService;
import be.kdg.springprojectebike.webapi.dto.TestDTO;
import be.kdg.springprojectebike.webapi.dto.mapper.TestMapper;
import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.enums.TestStatus;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.repository.test.TestRepository;
import be.kdg.springprojectebike.repository.user.TechnicianRepository;
import be.kdg.springprojectebike.repository.bike.CustomerBikeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TestService {

    private final TestRepository testRepository;
    private final TechnicianRepository technicianRepository;
    private final CustomerBikeRepository customerBikeRepository;
    private final ModelMapper modelMapper;
    private final QRCodeService qrCodeService;

    public TestService(TestRepository testRepository, TechnicianRepository technicianRepository, CustomerBikeRepository customerBikeRepository, ModelMapper modelMapper, QRCodeService qrCodeService) {
        this.testRepository = testRepository;
        this.technicianRepository = technicianRepository;
        this.customerBikeRepository = customerBikeRepository;
        this.modelMapper = modelMapper;
        this.qrCodeService = qrCodeService;
    }

    public TestDTO createTest(UUID technicianId, UUID bikeId) {
        Technician technician = technicianRepository.findById(technicianId)
                .orElseThrow(() -> new IllegalArgumentException("Technician not found"));
        CustomerBike bike = customerBikeRepository.findById(bikeId)
                .orElseThrow(() -> new IllegalArgumentException("Bike not found"));

        Test test = new Test();
        test.setTechnician(technician);
        test.setCustomerBike(bike);
        test.setTestStatus(TestStatus.NOT_STARTED);

        //Save here to generate UUID
        testRepository.save(test);

        test.setQrCodeFilePath(qrCodeService.saveQRCode(test.getUuid()));

        testRepository.save(test);

        return modelMapper.map(test, TestDTO.class);
    }

    public Optional<Test> findTestByUuid(UUID uuid) {
        return testRepository.findById(uuid);
    }


    public List<TestDTO> findAllTests() {
        return testRepository.findAll().stream()
                .map(TestMapper.INSTANCE::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public Test getTestById(UUID id) {
        Test test = testRepository.findByIdWithCheckList(id)
                .orElseThrow(() -> new IllegalArgumentException("Test not found"));

        // Force Hibernate to initialize the lazy collection
        test.getCheckList().size();  // This triggers the loading of the lazy collection

        return test;
    }

    public List<TestDTO> getTestsByCustomerBikeId(UUID customerBikeId) {
        CustomerBike customerBike = customerBikeRepository.findById(customerBikeId)
                .orElseThrow(() -> new NotFoundException("CustomerBike not found with id: " + customerBikeId));

        List<Test> tests = testRepository.findTestByCustomerBike(customerBike);

        return tests.stream()
                .map(test -> modelMapper.map(test, TestDTO.class))
                .collect(Collectors.toList());
    }


}
