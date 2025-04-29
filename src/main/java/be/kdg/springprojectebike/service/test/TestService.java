package be.kdg.springprojectebike.service.test;

import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.test.*;
import be.kdg.springprojectebike.domain.test.enums.PlannedTestStatus;
import be.kdg.springprojectebike.domain.test.enums.TestStatus;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.exceptions.NotFoundException;
import be.kdg.springprojectebike.repository.bike.CustomerBikeRepository;
import be.kdg.springprojectebike.repository.test.*;
import be.kdg.springprojectebike.repository.user.TechnicianRepository;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.util.QRCodeService;
import be.kdg.springprojectebike.webapi.dto.request.add.AddTestDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TestService {

    private final static Logger LOGGER = LoggerFactory.getLogger(TestService.class);

    private final TestRepository testRepository;
    private final TechnicianRepository technicianRepository;
    private final CustomerBikeRepository customerBikeRepository;
    private final PlannedTestRepository plannedTestRepository;
    private final TestPlannedTestRepository testPlannedTestRepository;
    private final CheckRepository checkRepository;
    private final TestCheckRepository testCheckRepository;
    private final QRCodeService qrCodeService;

    public TestService(TestRepository testRepository, TechnicianRepository technicianRepository, CustomerBikeRepository customerBikeRepository, PlannedTestRepository plannedTestRepository, TestPlannedTestRepository testPlannedTestRepository, CheckRepository checkRepository, TestCheckRepository testCheckRepository, QRCodeService qrCodeService) {
        this.testRepository = testRepository;
        this.technicianRepository = technicianRepository;
        this.customerBikeRepository = customerBikeRepository;
        this.plannedTestRepository = plannedTestRepository;
        this.testPlannedTestRepository = testPlannedTestRepository;
        this.checkRepository = checkRepository;
        this.testCheckRepository = testCheckRepository;
        this.qrCodeService = qrCodeService;
    }

    public Test createTest(AddTestDto AddTestDto) {

        // Fetch the technician and bike
        CustomerBike bike = customerBikeRepository.findById(AddTestDto.bikeId())
                .orElseThrow(() -> new IllegalArgumentException("Bike not found"));

        // Create a new Test object
        Test test = new Test();
        test.setCustomerBike(bike);
        test.setTestStatus(TestStatus.NOT_ASSIGNED);

        // Save the main test to generate the UUID
        test = testRepository.save(test);

        // Generate the QR code for the test and save it
        test.setQrCodeFilePath(qrCodeService.saveQRCode(test.getUuid()));

        // Fetch PlannedTests by UUID
        List<PlannedTest> plannedTests = plannedTestRepository.findAllById(AddTestDto.plannedTestIds());

        Test finalTest = test;

        List<TestPlannedTest> testPlannedTests = plannedTests.stream()
                .map(plannedTest -> new TestPlannedTest(finalTest, plannedTest, PlannedTestStatus.NOT_STARTED))
                .collect(Collectors.toList());

        // Save TestPlannedTests
        testPlannedTestRepository.saveAll(testPlannedTests);

        List<Check> allChecks = checkRepository.findAll();

        List<TestCheck> testChecks = allChecks.stream()
                .map(check -> new TestCheck(finalTest, check))
                .collect(Collectors.toList());

        //Save all TestCheck associations
        testCheckRepository.saveAll(testChecks);

        // Save the test again after setting QR code
        testRepository.save(test);

        return test;
    }

    /**
     * Method to assign a technician to a test
     *
     * @param testId the UUID of the test
     * @param technicianId the UUID of the technician
     * @return the updated Test
     */
    @Transactional
    public Test assignTechnicianToTest(UUID testId, UUID technicianId) {

        //Fetch Technician & Test
        Technician technician = technicianRepository.findById(technicianId)
                .orElseThrow(() -> new IllegalArgumentException("Technician not found"));

        Test test = getTestById(testId);

        //Set Technician
        test.setTechnician(technician);

        //Update Status to NOT_STARTED
        test.setTestStatus(TestStatus.NOT_STARTED);

        //Save Test after updating technician
        testRepository.save(test);

        return test;
    }



    public Optional<Test> findTestByUuid(UUID uuid) {
        return testRepository.findById(uuid);
    }


    public List<Test> findAllTests() {
        List<Test> tests = testRepository.findAll();
        LOGGER.info("Found {} tests", tests.size());
        return tests;
    }

    @Transactional
    public Test getTestById(UUID id) {
        Test test = testRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Test not found"));


        // Force Hibernate to initialize the lazy collection
        test.getPlannedTests().size();
        test.getTestChecks().size();

        System.out.println("LOOK: " + test.getTestChecks().size());

        return test;
    }

    public List<Test> getTestsByCustomerBikeId(UUID customerBikeId, CustomUserDetails userDetails) {

        String currentUserRole = userDetails.getAuthorities().iterator().next().getAuthority();

        CustomerBike customerBike = customerBikeRepository.findById(customerBikeId)
                .orElseThrow(() -> new NotFoundException("CustomerBike not found with id: " + customerBikeId));

        List<Test> tests = testRepository.findTestByCustomerBike(customerBike);

        return tests.stream()
                .filter(test -> {
                    if ("ROLE_CUSTOMER".equalsIgnoreCase(currentUserRole)) {
                        return test.getTestStatus() == TestStatus.COMPLETED;
                    }
                    return true;
                })
                .toList();
    }

    @Transactional
    public TestStatus nextStatus(UUID id) {
        Test test = getTestById(id);

        if (test == null) {
            throw new IllegalArgumentException("Test not found with id: " + id);
        }

        switch (test.getTestStatus()) {
            case NOT_ASSIGNED:
                test.setTestStatus(TestStatus.NOT_STARTED);
            case NOT_STARTED:
                test.setTestStatus(TestStatus.PRE_TEST);
                break;
            case PRE_TEST:
                test.setTestStatus(TestStatus.TESTING);
                break;
            case TESTING:
                test.setTestStatus(TestStatus.COMPLETED);
                break;
            case COMPLETED:
                throw new IllegalStateException("Test already completed");
            default:
                throw new IllegalStateException("Unknown test status: " + test.getTestStatus());
        }

        testRepository.save(test);

        return test.getTestStatus();
    }



}
