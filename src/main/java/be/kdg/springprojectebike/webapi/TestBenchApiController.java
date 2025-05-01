package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import be.kdg.springprojectebike.service.bench.TestBenchService;
import be.kdg.springprojectebike.webapi.dto.response.TestPlannedTestDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.TestPlannedTestMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/test-bench")
@RequiredArgsConstructor
public class TestBenchApiController {

    private final TestBenchService testBenchService;
    private final TestPlannedTestMapper testPlannedTestMapper;

    @PostMapping("/{uuid}")
    @PreAuthorize("hasRole('TECHNICIAN')")
    public ResponseEntity<TestPlannedTestDto> createTestBenchTest(@PathVariable UUID uuid) {
        TestPlannedTest testPlannedTest = testBenchService.sendPostRequest(uuid);
        TestPlannedTestDto dto = testPlannedTestMapper.toDto(testPlannedTest);

        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{uuid}")
    @PreAuthorize("hasRole('TECHNICIAN')")
    public ResponseEntity<TestPlannedTestDto> getTestBenchTest(@PathVariable UUID uuid) {
        TestPlannedTest testPlannedTest = testBenchService.getTestStatus(uuid);
        TestPlannedTestDto dto = testPlannedTestMapper.toDto(testPlannedTest);

        return ResponseEntity.ok(dto);
    }

}
