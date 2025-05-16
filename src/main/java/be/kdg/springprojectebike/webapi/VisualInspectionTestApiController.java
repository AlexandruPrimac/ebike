package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.service.test.VisualInspectionTestService;
import be.kdg.springprojectebike.webapi.dto.response.VisualInspectionTestDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.VisualInspectionTestMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/tests/{testId}/inspections")
@RequiredArgsConstructor
public class VisualInspectionTestApiController {

    private final VisualInspectionTestService visualInspectionTestService;
    private final VisualInspectionTestMapper visualInspectionTestMapper;


    @GetMapping
    public ResponseEntity<List<VisualInspectionTestDto>> getTestInspections(@PathVariable UUID testId) {
        List<VisualInspectionTestDto> dtos = visualInspectionTestService.getInspectionsForTest(testId).stream()
                .map(visualInspectionTestMapper::toDto)
                .toList();
        return ResponseEntity.ok(dtos);
    }
}
