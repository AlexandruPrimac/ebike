package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.test.TestService;
import be.kdg.springprojectebike.webapi.dto.TestDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/customer-bikes")
public class CustomerBikeApiController {

    private final TestService testService;

    public CustomerBikeApiController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/{bikeId}/tests")
    public ResponseEntity<List<TestDTO>> getTestsFromCustomerBike(@PathVariable UUID bikeId, @AuthenticationPrincipal CustomUserDetails userDetails) {
        List<TestDTO> testDTOS = testService.getTestsByCustomerBikeId(bikeId, userDetails);
        return ResponseEntity.ok(testDTOS);
    }

}
