package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.domain.report.Report;
import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.test.TestService;
import be.kdg.springprojectebike.webapi.dto.response.ReportDto;
import be.kdg.springprojectebike.webapi.dto.response.TestDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.ReportMapper;
import be.kdg.springprojectebike.webapi.dto.response.mapper.TestMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/customer-bikes")
@RequiredArgsConstructor
public class CustomerBikeApiController {

    //Services
    private final TestService testService;

    //Mappers
    private final ReportMapper reportMapper;

    @GetMapping("/{bikeId}/reports")
    public ResponseEntity<List<ReportDto>> getTestsFromCustomerBike(
            @PathVariable UUID bikeId,
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        List<Test> tests = testService.getTestsByCustomerBikeId(bikeId, userDetails);

        List<ReportDto> reportDtos = tests.stream()
                .flatMap(test -> test.getPlannedTests().stream())
                .map(TestPlannedTest::getReport)
                .map(reportMapper::toReportDto)
                .toList();

        return ResponseEntity.ok(reportDtos);
    }


}
