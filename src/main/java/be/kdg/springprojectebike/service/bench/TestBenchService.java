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
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import java.io.IOException;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class TestBenchService {

    private final WebClient webClient;
    private final TestBenchMapper testBenchMapper;
    private final TestPlannedTestRepository testPlannedTestRepository;
    private final DataCollectionService dataCollectionService;

    public TestPlannedTest sendPostRequest(UUID plannedTestUuid) {
        TestPlannedTest testPlannedTest = testPlannedTestRepository.findById(plannedTestUuid)
                .orElseThrow(() -> new IllegalArgumentException("Test Planned Test not found"));

        TestBenchDto dto = testBenchMapper.toDto(testPlannedTest);

        log.error(dto.toString());

        String response = webClient.post()
                .uri("/api/test")
                .body(BodyInserters.fromValue(dto))
                .retrieve()
                .bodyToMono(String.class)
                .block();

        log.info("API Response: {}", response);
        updateTestPlannedTestFromResponse(testPlannedTest, response);

        return testPlannedTest;
    }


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

        log.info("API Response: {}", response);

        updateTestPlannedTestFromResponse(testPlannedTest, response);

        return testPlannedTest;
    }

    private void updateTestPlannedTestFromResponse(TestPlannedTest testPlannedTest, String response) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            JsonNode jsonNode = objectMapper.readTree(response);
            String id = jsonNode.get("id").asText();
            String state = jsonNode.get("state").asText();

            log.info("Extracted id: {}", id);
            log.info("Extracted state: {}", state);

            testPlannedTest.setApiTestUuid(UUID.fromString(id));
            testPlannedTest.setStatus("COMPLETED".equals(state) ? PlannedTestStatus.COMPLETED : PlannedTestStatus.STARTED);

            if(testPlannedTest.getStatus() == PlannedTestStatus.COMPLETED){
                getTestBenchCSV(testPlannedTest.getApiTestUuid(), testPlannedTest.getUuid(), testPlannedTest.getTest().getUuid());
            }

            testPlannedTestRepository.save(testPlannedTest);
        } catch (JsonProcessingException e) {
            log.error("Failed to parse JSON", e);
        } catch (IOException | CsvException e) {
            throw new RuntimeException(e);
        }
    }

    private void getTestBenchCSV(UUID apiTestUuid, UUID plannestTestUuid, UUID testUuid) throws IOException, CsvException {

        String csvContent = webClient.get()
                .uri("/api/test/" + apiTestUuid + "/report")
                .retrieve()
                .bodyToMono(String.class)
                .block();

        dataCollectionService.processCSVData(csvContent, plannestTestUuid, testUuid);

//
//        for (String[] row : rows) {
//            log.info(Arrays.toString(row));
//        }
    }

}
