package be.kdg.springprojectebike.service.test;

import be.kdg.springprojectebike.domain.test.*;
import be.kdg.springprojectebike.domain.test.enums.PlannedTestStatus;
import be.kdg.springprojectebike.domain.test.enums.TestStatus;
import be.kdg.springprojectebike.repository.test.DataFrameRepository;
import be.kdg.springprojectebike.repository.test.TestPlannedTestRepository;
import be.kdg.springprojectebike.repository.test.TestRepository;
import be.kdg.springprojectebike.util.UnitMapper;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.*;
import java.io.IOException;
import java.io.StringReader;
import java.time.Instant;
import java.util.*;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DataCollectionService {
    private final DataFrameRepository dataFrameRepository;
    private final TestPlannedTestRepository testPlannedTestRepository;

    public void processCSVData(String csvContent, UUID plannedTestUuid, UUID testUuid) throws IOException, CsvException {
        TestPlannedTest testPlannedTest = testPlannedTestRepository.findById(plannedTestUuid)
                .orElseThrow(() -> new IllegalArgumentException("Test not found"));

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

    }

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

    private DataPoint createDataPoint(String header, String value) {
        DataPoint dataPoint = new DataPoint();
        dataPoint.setName(header);
        dataPoint.setUnit(UnitMapper.determineUnit(header));

        if (value.equalsIgnoreCase("true") || value.equalsIgnoreCase("false")) {
            dataPoint.setBoolValue(Boolean.parseBoolean(value));
            dataPoint.setValue(null);
        }
        else {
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
}
