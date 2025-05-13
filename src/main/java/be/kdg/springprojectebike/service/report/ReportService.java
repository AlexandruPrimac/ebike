package be.kdg.springprojectebike.service.report;

import be.kdg.springprojectebike.domain.report.Report;
import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.repository.report.ReportRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReportService {

    private final ReportRepository reportRepository;

    @Transactional
    public Report getTestById(UUID id) {

        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Report not found"));

        return report;
    }

}
