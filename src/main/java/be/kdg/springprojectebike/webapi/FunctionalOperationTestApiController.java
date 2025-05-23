package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.domain.test.enums.ConditionStatus;
import be.kdg.springprojectebike.domain.test.enums.FunctionStatus;
import be.kdg.springprojectebike.service.test.FunctionalOperationTestsService;
import be.kdg.springprojectebike.webapi.dto.response.FunctionalOperationTestDto;
import be.kdg.springprojectebike.webapi.dto.response.VisualInspectionTestDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.FunctionalOperationTestMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/tests/{testUuid}/operations")
@RequiredArgsConstructor
public class FunctionalOperationTestApiController {

    private final FunctionalOperationTestsService functionalOperationTestsService;
    private final FunctionalOperationTestMapper functionalOperationTestMapper;


    @GetMapping
    public ResponseEntity<List<FunctionalOperationTestDto>> getTestInspections(@PathVariable UUID testUuid) {
        List<FunctionalOperationTestDto> dtos = functionalOperationTestsService.getFunctionForTest(testUuid).stream()
                .map(functionalOperationTestMapper::toDto)
                .toList();
        return ResponseEntity.ok(dtos);
    }

    @PatchMapping("/status")
    public ResponseEntity<Void> updateInspectionStatus(
            @PathVariable UUID testUuid,
            @RequestParam FunctionStatus status) {

        log.info("Updating FunctionalOperation status for test {} with status {}", testUuid, status);

        functionalOperationTestsService.updateFunctionalOperationTest(testUuid, status);
        return ResponseEntity.ok().build();
    }

}
