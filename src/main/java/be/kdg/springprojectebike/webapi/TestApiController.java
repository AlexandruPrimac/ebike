package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.webapi.dto.CreateTestDTO;
import be.kdg.springprojectebike.webapi.dto.TestDTO;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.test.TestService;
import be.kdg.springprojectebike.util.AuthComponent;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tests")
public class TestApiController {

    private final TestService testService;
    private final AuthComponent authComponent;

    public TestApiController(TestService testService, AuthComponent authComponent) {
        this.testService = testService;
        this.authComponent = authComponent;
    }

    @GetMapping()
    public ResponseEntity<List<TestDTO>> getAllTests(@AuthenticationPrincipal CustomUserDetails userDetails) {
        if (!authComponent.hasPermissionTechnician(userDetails)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        List<TestDTO> tests = testService.findAllTests();

        return ResponseEntity.ok(tests);
    }

    @PostMapping()
    @PreAuthorize("hasRole('TECHNICIAN')")
    public ResponseEntity<TestDTO> createTest(@Valid @RequestBody CreateTestDTO dto) {
        TestDTO createdTest = testService.createTest(dto.getTechnicianId(), dto.getBikeId());

        return ResponseEntity.ok(createdTest);
    }
}
