package be.kdg.springprojectebike.service.test;

import be.kdg.springprojectebike.domain.report.Report;
import be.kdg.springprojectebike.domain.test.*;
import be.kdg.springprojectebike.domain.test.enums.PlannedTestStatus;
import be.kdg.springprojectebike.domain.test.enums.TestStatus;
import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.repository.report.ReportRepository;
import be.kdg.springprojectebike.repository.test.DataFrameRepository;
import be.kdg.springprojectebike.repository.test.TestPlannedTestRepository;
import be.kdg.springprojectebike.repository.test.TestRepository;
import be.kdg.springprojectebike.service.report.ReportService;
import be.kdg.springprojectebike.util.UnitMapper;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import jakarta.mail.MessagingException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.StringReader;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;


/**
 * Service class for handling test operations including completion checks and CSV data processing.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DataCollectionService {
    private final DataFrameRepository dataFrameRepository;
    private final TestPlannedTestRepository testPlannedTestRepository;
    private final TestRepository testRepository;
    private final ReportService reportService;

    /**
     * Checks if all planned tests for a given test UUID are completed and updates the test status accordingly.
     *
     * @param testUuid The UUID of the test to check
     * @throws IllegalArgumentException if the test is not found
     */
    @Transactional
    public boolean checkCompleteTest(UUID testUuid) {
        Test test = testRepository.findById(testUuid)
                .orElseThrow(() -> new IllegalArgumentException("Test not found"));

        log.info("Check complete test with uuid {}", testUuid);

        List<TestPlannedTest> testPlannedTests = testPlannedTestRepository.findTestPlannedTestsByTest(test);

        if(allPlannedTestCompleted(testPlannedTests)){
            log.info("All planned tests completed");
            test.setTestStatus(TestStatus.COMPLETED);
            testRepository.save(test);

            return true;
        }

        return false;
    }

    /**
     * Processes CSV data for a planned test and creates corresponding data frames and data points.
     *
     * @param csvContent The CSV content as a string
     * @param plannedTestUuid The UUID of the planned test
     * @param testUuid The UUID of the parent test
     * @throws IOException if there's an error reading the CSV
     * @throws CsvException if there's an error parsing the CSV
     * @throws IllegalArgumentException if the planned test is not found or data is invalid
     */
    public void processCSVData(String csvContent, UUID plannedTestUuid, UUID testUuid) throws IOException, CsvException, MessagingException {
        TestPlannedTest testPlannedTest = testPlannedTestRepository.findById(plannedTestUuid)
                .orElseThrow(() -> new IllegalArgumentException("TestPlannedTest not found"));

        CSVReader reader = new CSVReader(new StringReader(csvContent));
        List<String[]> rows = reader.readAll();

        if (rows.isEmpty()) {
            return;
        }

        String[] headers = rows.getFirst();
        List<DataFrame> savedFrames = new ArrayList<>();

        log.debug("Headers: {}", Arrays.toString(headers));

        for (int i = 1; i < rows.size(); i++) {
            String[] values = rows.get(i);
            log.debug("Row: {}", Arrays.toString(values));
            DataFrame dataFrame = createDataFrameFromCSVRow(headers, values, testPlannedTest);
            savedFrames.add(dataFrame);
            log.debug("Processed data frame with {} data points", dataFrame.getDataPoints().size());
        }

        dataFrameRepository.saveAll(savedFrames);

        //Complete Tests
        boolean isCompleted = checkCompleteTest(testUuid);

        if (isCompleted) {
            Report report = new Report();
            report.setTestPlannedTest(testPlannedTest);
            testPlannedTest.setReport(report);

            testPlannedTestRepository.save(testPlannedTest);

            //Fetch test again to get report with UUID
            TestPlannedTest test = testPlannedTestRepository.findById(plannedTestUuid)
                    .orElseThrow(() -> new IllegalArgumentException("TestPlannedTest not found"));

            reportService.generateReport(test.getReport());
        }

    }

    /**
     * Creates a DataFrame from a CSV row with associated data points.
     *
     * @param headers The column headers from the CSV
     * @param values The row values from the CSV
     * @param testPlannedTest The associated planned test
     * @return The created DataFrame
     * @throws IllegalArgumentException if headers/values length mismatch or invalid data
     */
    private DataFrame createDataFrameFromCSVRow(String[] headers, String[] values, TestPlannedTest testPlannedTest) {
        if (headers.length != values.length) {
            throw new IllegalArgumentException("Headers and values must have the same length");
        }

        // Create new DataFrame
        DataFrame dataFrame = new DataFrame();
        dataFrame.setTimestamp(Instant.parse(values[0] + "Z"));
        dataFrame.setTestPlannedTest(testPlannedTest);

        // Create DataPoints for all other columns
        List<DataPoint> dataPoints = new ArrayList<>();
        for (int i = 1; i < headers.length; i++) {
            if (values[i] != null && !values[i].isEmpty()) {
                DataPoint dataPoint = createDataPoint(headers[i], values[i]);
                dataPoint.setDataFrame(dataFrame);
                dataPoints.add(dataPoint);
            }
        }

        dataFrame.setDataPoints(dataPoints);
        return dataFrame;
    }

    /**
     * Creates a DataPoint from a header-value pair.
     *
     * @param header The data point name/header
     * @param value The data point value as string
     * @return The created DataPoint
     * @throws IllegalArgumentException if value is neither boolean nor numeric
     */
    private DataPoint createDataPoint(String header, String value) {
        DataPoint dataPoint = new DataPoint();
        dataPoint.setName(header);
        dataPoint.setUnit(UnitMapper.determineUnit(header));

        if (value.equalsIgnoreCase("true") || value.equalsIgnoreCase("false")) {
            dataPoint.setBoolValue(Boolean.parseBoolean(value));
            dataPoint.setValue(null);
        } else {
            try {
                dataPoint.setValue(Double.parseDouble(value));
                dataPoint.setBoolValue(null);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(
                        String.format("Value '%s' for header '%s' is neither boolean nor numeric", value, header)
                );
            }
        }

        return dataPoint;
    }

    /**
     * Checks if all planned tests in the list are completed.
     *
     * @param testPlannedTests List of planned tests to check
     * @return true if all tests are completed, false otherwise
     */
    private boolean allPlannedTestCompleted(List<TestPlannedTest> testPlannedTests) {
        if (testPlannedTests.isEmpty()) {
            log.debug("No planned tests found.");
            return false;
        }

        boolean allCompleted = testPlannedTests.stream()
                .allMatch(test -> test.getStatus() == PlannedTestStatus.COMPLETED);

        log.debug("Checked {} planned tests: all completed = {}", testPlannedTests.size(), allCompleted);

        return allCompleted;
    }

}
