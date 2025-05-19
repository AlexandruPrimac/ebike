package be.kdg.springprojectebike.service.bench;

import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import be.kdg.springprojectebike.domain.test.enums.PlannedTestStatus;
import be.kdg.springprojectebike.repository.test.TestPlannedTestRepository;
import be.kdg.springprojectebike.service.test.DataCollectionService;
import be.kdg.springprojectebike.webapi.dto.response.TestBenchDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.TestBenchMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.opencsv.exceptions.CsvException;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import java.io.IOException;
import java.util.UUID;

/**
 * Service for managing interactions with the test bench system.
 * Handles test initialization, status monitoring, and data collection.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TestBenchService {

    private final WebClient webClient;
    private final TestBenchMapper testBenchMapper;
    private final TestPlannedTestRepository testPlannedTestRepository;
    private final DataCollectionService dataCollectionService;

    /**
     * Sends a POST request to initiate a test on the test bench system.
     *
     * @param plannedTestUuid UUID of the planned test to execute
     * @return The updated TestPlannedTest entity
     * @throws IllegalArgumentException if the planned test is not found
     */
    public TestPlannedTest sendPostRequest(UUID plannedTestUuid) {
        TestPlannedTest testPlannedTest = testPlannedTestRepository.findById(plannedTestUuid)
                .orElseThrow(() -> new IllegalArgumentException("Test Planned Test not found"));

        TestBenchDto dto = testBenchMapper.toDto(testPlannedTest);

        log.debug(dto.toString());

        String response = webClient.post()
                .uri("/api/test")
                .body(BodyInserters.fromValue(dto))
                .retrieve()
                .bodyToMono(String.class)
                .block();

        log.debug("API Response: {}", response);
        updateTestPlannedTestFromResponse(testPlannedTest, response);

        return testPlannedTest;
    }

    /**
     * Retrieves the current status of a test from the test bench system.
     *
     * @param plannedTestUuid UUID of the planned test to check
     * @return The updated TestPlannedTest entity
     * @throws IllegalArgumentException if the planned test is not found
     */
    public TestPlannedTest getTestStatus(UUID plannedTestUuid) {
        TestPlannedTest testPlannedTest = testPlannedTestRepository.findById(plannedTestUuid)
                .orElseThrow(() -> new IllegalArgumentException("Test Planned Test not found"));

        if(testPlannedTest.getStatus() == PlannedTestStatus.NOT_STARTED || testPlannedTest.getStatus() == PlannedTestStatus.COMPLETED){
            return testPlannedTest;
        }

        UUID apiTestUuid = testPlannedTest.getApiTestUuid();

        String response = webClient.get()
                .uri("/api/test/" + apiTestUuid)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        log.debug("API Response: {}", response);

        updateTestPlannedTestFromResponse(testPlannedTest, response);

        return testPlannedTest;
    }

    /**
     * Updates a TestPlannedTest entity based on API response data.
     *
     * @param testPlannedTest The test entity to update
     * @param response The raw JSON response from the test bench API
     * @throws RuntimeException if there are parsing or processing errors
     */
    private void updateTestPlannedTestFromResponse(TestPlannedTest testPlannedTest, String response) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            JsonNode jsonNode = objectMapper.readTree(response);
            String id = jsonNode.get("id").asText();
            String state = jsonNode.get("state").asText();

            log.debug("Extracted id: {}", id);
            log.debug("Extracted state: {}", state);

            testPlannedTest.setApiTestUuid(UUID.fromString(id));
            testPlannedTest.setStatus("COMPLETED".equals(state) ? PlannedTestStatus.COMPLETED : PlannedTestStatus.STARTED);

            //Update Status
            testPlannedTestRepository.save(testPlannedTest);

            if(testPlannedTest.getStatus() == PlannedTestStatus.COMPLETED){
                getTestBenchCSV(testPlannedTest.getApiTestUuid(), testPlannedTest.getUuid(), testPlannedTest.getTest().getUuid());
            }

            testPlannedTestRepository.save(testPlannedTest);
        } catch (JsonProcessingException e) {
            log.error("Failed to parse JSON", e);
        } catch (IOException | CsvException e) {
            throw new RuntimeException(e);
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Retrieves CSV test report data from the test bench system and processes it.
     *
     * @param apiTestUuid UUID of the test in the external system
     * @param plannedTestUuid UUID of the local planned test
     * @param testUuid UUID of the parent test
     * @throws IOException if there are communication errors
     * @throws CsvException if there are CSV parsing errors
     */
    private void getTestBenchCSV(UUID apiTestUuid, UUID plannedTestUuid, UUID testUuid) throws IOException, CsvException, MessagingException {

        String csvContent = webClient.get()
                .uri("/api/test/" + apiTestUuid + "/report")
                .retrieve()
                .bodyToMono(String.class)
                .block();

        dataCollectionService.processCSVData(csvContent, plannedTestUuid, testUuid);
    }

}
