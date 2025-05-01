package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.domain.util.TestCheckResponse;
import be.kdg.springprojectebike.service.test.TestCheckService;
import be.kdg.springprojectebike.webapi.dto.response.TestCheckCompletionDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/test-checks")
@RequiredArgsConstructor
public class TestCheckApiController {
    private final TestCheckService testCheckService;

    @PatchMapping("/{id}/complete")
    public ResponseEntity<TestCheckCompletionDto> markTestCheckAsCompleted(@PathVariable UUID id) {
        TestCheckResponse testCheckResponse = testCheckService.markAsCompleted(id);

        if (!testCheckResponse.isUpdatedSuccess()) {
            return ResponseEntity.notFound().build();
        }

        boolean allChecksCompleted = testCheckService.completeAllChecks(testCheckResponse.getTest());
        TestCheckCompletionDto responseDto = new TestCheckCompletionDto(
                true,
                allChecksCompleted
        );

        return ResponseEntity.ok(responseDto);
    }
}
