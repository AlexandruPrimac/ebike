package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.service.test.TestCheckService;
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
    public ResponseEntity<Void> markTestCheckAsCompleted(@PathVariable UUID id) {
        boolean updated = testCheckService.markAsCompleted(id);
        if (updated) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
