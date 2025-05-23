package be.kdg.springprojectebike.service.test;

import be.kdg.springprojectebike.controller.viewmodel.LocationViewModel;
import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.location.Location;
import be.kdg.springprojectebike.domain.test.*;
import be.kdg.springprojectebike.domain.test.enums.ConditionStatus;
import be.kdg.springprojectebike.domain.test.enums.FunctionStatus;
import be.kdg.springprojectebike.domain.test.enums.PlannedTestStatus;
import be.kdg.springprojectebike.domain.test.enums.TestStatus;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.exceptions.NotFoundException;
import be.kdg.springprojectebike.repository.bike.CustomerBikeRepository;
import be.kdg.springprojectebike.repository.location.LocationRepository;
import be.kdg.springprojectebike.repository.test.*;
import be.kdg.springprojectebike.repository.user.TechnicianRepository;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.webapi.dto.request.add.AddTestDto;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service class for managing test operations including retrieval, filtering, and status transitions.
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TestService {

    private final TestRepository testRepository;
    private final TechnicianRepository technicianRepository;
    private final CustomerBikeRepository customerBikeRepository;
    private final PlannedTestRepository plannedTestRepository;
    private final TestPlannedTestRepository testPlannedTestRepository;
    private final VisualInspectionRepository visualInspectionRepository;
    private final VisualInspectionTestRepository visualInspectionTestRepository;
    private final FunctionalOperationRepository functionalOperationRepository;
    private final FunctionalOperationTestRepository functionalOperationTestRepository;
    private final CheckRepository checkRepository;
    private final TestCheckRepository testCheckRepository;
    private final LocationRepository locationRepository;

    /**
     * Creates a new test with all associated entities and generates a QR code for it.
     *
     * @param addTestDto DTO containing the necessary information to create a test
     *                   (bike ID and list of planned test IDs)
     * @return The newly created Test entity with all associations
     * @throws IllegalArgumentException if the specified bike is not found
     */
    public Test createTest(AddTestDto addTestDto) {

        // Fetch the technician and bike
        CustomerBike bike = customerBikeRepository.findById(addTestDto.bikeId())
                .orElseThrow(() -> new IllegalArgumentException("Bike not found!"));

        Location location = locationRepository.findById(addTestDto.locationId())
                .orElseThrow(() -> new IllegalArgumentException("Location not found!"));

        // Create a new Test object
        Test test = new Test();
        test.setCustomerBike(bike);
        test.setLocation(location);
        test.setTestStatus(TestStatus.NOT_ASSIGNED);

        // Save the main test to generate the UUID
        test = testRepository.save(test);

        // Fetch PlannedTests by UUID
        List<PlannedTest> plannedTests = plannedTestRepository.findAllById(addTestDto.plannedTestIds());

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

        // Create VisualInspectionTest records for all default inspections
        List<VisualInspection> defaultInspections = visualInspectionRepository.findAll();
        List<VisualInspectionTest> inspectionTests = defaultInspections.stream()
                .map(inspection -> {
                    VisualInspectionTest inspectionTest = new VisualInspectionTest();
                    inspectionTest.setVisualInspection(inspection);
                    inspectionTest.setTest(finalTest);
                    inspectionTest.setStatus(ConditionStatus.NOT_CHECKED);
                    return inspectionTest;
                })
                .collect(Collectors.toList());
        visualInspectionTestRepository.saveAll(inspectionTests);

        // Create FunctionOperationTest records for all default operations
        List<FunctionalOperation> defaultOperations = functionalOperationRepository.findAll();
        List<FunctionalOperationTest> operationTests = defaultOperations.stream()
                .map(operation -> {
                    FunctionalOperationTest operationTest = new FunctionalOperationTest();
                    operationTest.setFunctionalOperation(operation);
                    operationTest.setTest(finalTest);
                    operationTest.setStatus(FunctionStatus.NOT_CHECKED);
                    return operationTest;
                })
                .collect(Collectors.toList());
        functionalOperationTestRepository.saveAll(operationTests);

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


    /**
     * Finds a test by its UUID.
     *
     * @param uuid The UUID of the test to find
     * @return Optional containing the test if found, empty otherwise
     */
    public Optional<Test> findTestByUuid(UUID uuid) {
        return testRepository.findById(uuid);
    }


    /**
     * Retrieves all tests from the repository.
     *
     * @return List of all tests with logging of the count
     */
    public List<Test> findAllTests() {
        List<Test> tests = testRepository.findAll();
        log.info("Found {} tests", tests.size());
        return tests;
    }

    @Transactional
    public Test getTestById(UUID id) {
        Test test = testRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Test not found"));


        // Force Hibernate to initialize the lazy collection
        test.getPlannedTests().size();
        test.getTestChecks().size();

        return test;
    }

    /**
     * Gets tests associated with a customer bike, filtered by user role.
     * Customers can only see completed tests, while other roles see all tests.
     *
     * @param customerBikeId The UUID of the customer bike
     * @param userDetails The authenticated user's details
     * @return Filtered list of tests based on user role
     * @throws NotFoundException if the customer bike is not found
     */
    public List<Test> getTestsByCustomerBikeId(UUID customerBikeId, CustomUserDetails userDetails) {

        String currentUserRole = userDetails.getAuthorities().iterator().next().getAuthority();

        List<Test> tests = testRepository.findByBikeIdWithPlannedTests(customerBikeId);
        log.info("Found {} tests", tests.size());

        return tests.stream()
                .filter(test -> {
                    if ("ROLE_CUSTOMER".equalsIgnoreCase(currentUserRole)) {
                        return test.getTestStatus() == TestStatus.COMPLETED;
                    }
                    return true;
                })
                .toList();
    }

    /**
     * Advances the test to its next status in the workflow.
     *
     * Workflow progression: NOT_ASSIGNED → NOT_STARTED → PRE_TEST → TESTING → COMPLETED
     *
     * @param id The UUID of the test to update
     * @return The new test status
     * @throws IllegalArgumentException if the test is not found
     * @throws IllegalStateException if the test is already completed or has an unknown status
     * @Transactional Ensures atomic status update
     */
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

    @Transactional
    public void archiveTest(UUID testId) {
        Test test = testRepository.findById(testId)
                .orElseThrow(() -> new EntityNotFoundException("Test not found"));

        test.setTestStatus(TestStatus.ARCHIVED);
        testRepository.save(test);
    }


    public void unarchiveTest(UUID testId) {
        Test test = testRepository.findById(testId)
                .orElseThrow(() -> new EntityNotFoundException("Test not found"));

        test.setTestStatus(TestStatus.NOT_STARTED);
        testRepository.save(test);
    }

    public List<LocationViewModel> getAllTestLocations() {
        return testRepository.findAll()
                .stream()
                .map(Test::getLocation)
                .distinct()
                .map(LocationViewModel::from)
                .toList();
    }
}
