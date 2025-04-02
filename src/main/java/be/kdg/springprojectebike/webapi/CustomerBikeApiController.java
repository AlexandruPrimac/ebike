package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.test.TestService;
import be.kdg.springprojectebike.webapi.dto.response.TestDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.TestMapper;
import lombok.RequiredArgsConstructor;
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
@RequiredArgsConstructor
public class CustomerBikeApiController {

    //Services
    private final TestService testService;

    //Mappers
    private final TestMapper testMapper;

    @GetMapping("/{bikeId}/tests")
    public ResponseEntity<List<TestDto>> getTestsFromCustomerBike(@PathVariable UUID bikeId, @AuthenticationPrincipal CustomUserDetails userDetails) {
        List<TestDto> testDTOOLDS = testService.getTestsByCustomerBikeId(bikeId, userDetails).stream()
                .map(testMapper::toTestDto).toList();

        return ResponseEntity.ok(testDTOOLDS);
    }

}
