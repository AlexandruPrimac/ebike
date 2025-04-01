package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.domain.test.enums.TestStatus;
import be.kdg.springprojectebike.service.test.PlannedTestService;
import be.kdg.springprojectebike.service.util.QRCodeService;
import be.kdg.springprojectebike.webapi.dto.CreateTestDTO;
import be.kdg.springprojectebike.webapi.dto.TestDTO;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.test.TestService;
import be.kdg.springprojectebike.util.AuthComponent;
import be.kdg.springprojectebike.webapi.dto.response.PlannedTestDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.PlannedTestMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tests")
public class TestApiController {

    //Services
    private final TestService testService;
    private final PlannedTestService plannedTestService;
    private final QRCodeService qrCodeService;

    //Auth
    private final AuthComponent authComponent;

    //Mappers
    private final PlannedTestMapper plannedTestMapper;

    public TestApiController(TestService testService, AuthComponent authComponent, PlannedTestService plannedTestService, QRCodeService qrCodeService, PlannedTestMapper plannedTestMapper) {
        this.testService = testService;
        this.authComponent = authComponent;
        this.plannedTestService = plannedTestService;
        this.qrCodeService = qrCodeService;
        this.plannedTestMapper = plannedTestMapper;
    }

    @GetMapping()
    public ResponseEntity<List<TestDTO>> getAllTests(@AuthenticationPrincipal CustomUserDetails userDetails) {
        if (!authComponent.hasPermissionTechnician(userDetails)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        List<TestDTO> tests = testService.findAllTests();

        return ResponseEntity.ok(tests);
    }

    @GetMapping("/test-types")
    public ResponseEntity<List<PlannedTestDto>> getAllPlannedTests() {
        List<PlannedTestDto> plannedTests = plannedTestService.getAllPlannedTests().stream()
                .map(plannedTestMapper::toPlannedTestDto).toList();
        return ResponseEntity.ok(plannedTests);
    }

    @PatchMapping("/{testId}/start")
    public ResponseEntity<TestStatus> startTest(@PathVariable UUID testId) {
        try {
            TestStatus testStatus = testService.nextStatus(testId);
            return ResponseEntity.ok(testStatus);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(null);
        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(null);
        }
    }

    @PostMapping()
    @PreAuthorize("hasRole('TECHNICIAN')")
    public ResponseEntity<TestDTO> createTest(@Valid @RequestBody CreateTestDTO dto, @AuthenticationPrincipal CustomUserDetails userDetails) {
        TestDTO createdTest = testService.createTest(dto, userDetails.getId());

        return ResponseEntity.ok(createdTest);
    }

    @GetMapping("/{uuid}/qrcode")
    public ResponseEntity<byte[]> getQRCode(@PathVariable UUID uuid) {
        try {
            byte[] qrCode = qrCodeService.getQRCodeBytes(uuid.toString());
            return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_PNG)
                    .body(qrCode);
        } catch (IOException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
