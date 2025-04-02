package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.service.bike.CustomerBikeService;
import be.kdg.springprojectebike.service.test.TestService;
import be.kdg.springprojectebike.service.user.CustomerService;
import be.kdg.springprojectebike.service.user.TechnicianService;
import be.kdg.springprojectebike.util.AuthComponent;
import be.kdg.springprojectebike.util.SecurityUtils;
import be.kdg.springprojectebike.webapi.dto.response.CustomerBikeDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.CustomerBikeMapper;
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

    //Services
    private final TestService testService;
    private final CustomerBikeService customerBikeService;
    private final TechnicianService technicianService;
    private final CustomerService customerService;

    //Auth
    private final AuthComponent authComponent;

    //Mappers
    private final CustomerBikeMapper customerBikeMapper;

    @GetMapping
    public String technicianTests(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        List<Test> tests = testService.findAllTests();
        model.addAttribute("tests", tests);
        SecurityUtils.addUserDetailsToModel(userDetails, model, "role", "username");

        return "tests/test-all";
    }

    // Show Create Test Form
    @GetMapping("/create")
    public String showCreateTestForm(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        List<Customer> customers = customerService.getAllCustomers(); // Fetch customers
        Technician technician = technicianService.findTechnicianById(userDetails.getId());

        model.addAttribute("customers", customers);
        model.addAttribute("technician", technician);
        SecurityUtils.addUserDetailsToModel(userDetails, model, "role", "username");

        return "tests/test-create";
    }

    @GetMapping("/{id}")
    public String showCreateTestForm(@PathVariable UUID id,  @AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        Test test = testService.getTestById(id);

        model.addAttribute("test", test);
        SecurityUtils.addUserDetailsToModel(userDetails, model, "role", "username");

        return "tests/test-technician";
    }

    @GetMapping("/{id}/bikes")
    public ResponseEntity<List<CustomerBikeDto>> getBikesByCustomerId(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        if (!authComponent.hasPermission(userDetails, id)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        List<CustomerBikeDto> customerBikes = customerBikeService.getBikesByCustomerId(id).stream()
                .map(customerBikeMapper::toCustomerBikeDto).toList();

        SecurityUtils.addUserDetailsToModel(userDetails, model, "role", "username");

        return ResponseEntity.ok(customerBikes);
    }

}