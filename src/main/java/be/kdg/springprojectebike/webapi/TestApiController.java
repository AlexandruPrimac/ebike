package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.domain.test.enums.TestStatus;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.test.PlannedTestService;
import be.kdg.springprojectebike.service.test.TestService;
import be.kdg.springprojectebike.service.util.QRCodeService;
import be.kdg.springprojectebike.util.AuthComponent;
import be.kdg.springprojectebike.webapi.dto.request.add.AddTestDto;
import be.kdg.springprojectebike.webapi.dto.response.PlannedTestDto;
import be.kdg.springprojectebike.webapi.dto.response.TestDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.PlannedTestMapper;
import be.kdg.springprojectebike.webapi.dto.response.mapper.TestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
@RequiredArgsConstructor
public class TestApiController {

    //Services
    private static final Logger logger = LoggerFactory.getLogger(TestApiController.class);
    private final TestService testService;
    private final PlannedTestService plannedTestService;
    private final QRCodeService qrCodeService;

    //Auth
    private final AuthComponent authComponent;

    //Mappers
    private final PlannedTestMapper plannedTestMapper;
    private final TestMapper testMapper;

    @GetMapping()
    public ResponseEntity<List<TestDto>> getAllTests(@AuthenticationPrincipal CustomUserDetails userDetails) {
        if (!authComponent.hasPermissionTechnician(userDetails)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        List<TestDto> tests = testService.findAllTests().stream()
                .map(testMapper::toTestDto).toList();

        return ResponseEntity.ok(tests);
    }

    @PreAuthorize("hasRole('ADMIN') or hasRole('SUPER_ADMIN')")
    @PostMapping("/archive/{id}")
    public ResponseEntity<Void> archiveTest(@PathVariable UUID id) {
        testService.archiveTest(id); // Call your service
        return ResponseEntity.ok().build();
    }

    @PreAuthorize("hasRole('ADMIN') or hasRole('SUPER_ADMIN')")
    @PostMapping("/unarchive/{id}")
    public ResponseEntity<Void> unarchiveTest(@PathVariable UUID id){
        testService.unarchiveTest(id);
        return ResponseEntity.ok().build();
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

    @PatchMapping("/{testId}/assign/{technicianId}")
    public ResponseEntity<TestDto> assignTest(@PathVariable UUID testId, @PathVariable UUID technicianId, @AuthenticationPrincipal CustomUserDetails userDetails) {

        if (!authComponent.hasPermissionTechnician(userDetails)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        try {
            TestDto test = testMapper.toTestDto(testService.assignTechnicianToTest(testId, technicianId));
            return ResponseEntity.ok(test);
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
    public ResponseEntity<TestDto> createTest(@Valid @RequestBody AddTestDto addTestDto) {
        logger.info("🚀 AddTestDto received:");
        logger.info("bikeId: {}", addTestDto.bikeId());
        logger.info("locationId: {}", addTestDto.locationId());
        logger.info("plannedTestIds: {}", addTestDto.plannedTestIds());
        TestDto createdTest = testMapper.toTestDto(testService.createTest(addTestDto));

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
