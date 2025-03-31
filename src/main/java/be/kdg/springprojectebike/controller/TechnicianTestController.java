package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.webapi.dto.CustomerBikeDTO;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.service.bike.CustomerBikeService;
import be.kdg.springprojectebike.service.test.TestService;
import be.kdg.springprojectebike.service.user.CustomerService;
import be.kdg.springprojectebike.service.user.TechnicianService;
import be.kdg.springprojectebike.util.AuthComponent;
import be.kdg.springprojectebike.webapi.dto.TestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/technician/tests")
@RequiredArgsConstructor
public class TechnicianTestController {
    private final TestService testService;
    private final CustomerBikeService bikeService;
    private final CustomerBikeService customerBikeService;
    private final TechnicianService technicianService;
    private final CustomerService customerService;
    private final AuthComponent authComponent;


    @GetMapping
    public String technicianTests(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        List<TestDTO> tests = testService.findAllTests();
        model.addAttribute("username", userDetails.getUsername());
        model.addAttribute("tests", tests);
        return "tests/test-all";
    }

    // Show Create Test Form
    @GetMapping("/create")
    public String showCreateTestForm(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        List<Customer> customers = customerService.getAllCustomers(); // Fetch customers
        Technician technician = technicianService.findTechnicianById(userDetails.getId());

        model.addAttribute("username", userDetails.getUsername());
        model.addAttribute("customers", customers);
        model.addAttribute("technician", technician);
        return "tests/test-create";
    }

    @GetMapping("/{id}")
    public String showCreateTestForm(@PathVariable UUID id,  @AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        Test test = testService.getTestById(id);

        model.addAttribute("username", userDetails.getUsername());
        model.addAttribute("test", test);
        return "tests/test-technician";
    }

    @GetMapping("/{id}/bikes")
    public ResponseEntity<List<CustomerBikeDTO>> getBikesByCustomerId(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        if (!authComponent.hasPermission(userDetails, id)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        List<CustomerBikeDTO> customerBikeDTOS = customerBikeService.getBikesByCustomerId(id);
        return ResponseEntity.ok(customerBikeDTOS);
    }

}