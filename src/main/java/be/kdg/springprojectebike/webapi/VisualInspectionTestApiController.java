package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.domain.test.enums.ConditionStatus;
import be.kdg.springprojectebike.service.test.VisualInspectionTestService;
import be.kdg.springprojectebike.webapi.dto.response.VisualInspectionTestDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.VisualInspectionTestMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/tests/{testUuid}/inspections")
@RequiredArgsConstructor
public class VisualInspectionTestApiController {

    private final VisualInspectionTestService visualInspectionTestService;
    private final VisualInspectionTestMapper visualInspectionTestMapper;


    @GetMapping
    public ResponseEntity<List<VisualInspectionTestDto>> getTestInspections(@PathVariable UUID testUuid) {
        List<VisualInspectionTestDto> dtos = visualInspectionTestService.getInspectionsForTest(testUuid).stream()
                .map(visualInspectionTestMapper::toDto)
                .toList();
        return ResponseEntity.ok(dtos);
    }

    @PatchMapping("/status")
    public ResponseEntity<Void> updateInspectionStatus(
            @PathVariable UUID testUuid,
            @RequestParam ConditionStatus status) {

        log.info("Updating inspection status for test {} with status {}", testUuid, status);

        visualInspectionTestService.updateInspectionStatus(testUuid, status);
        return ResponseEntity.ok().build();
    }
}
