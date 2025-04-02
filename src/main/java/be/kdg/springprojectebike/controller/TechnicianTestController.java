package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.bike.CustomerBikeService;
import be.kdg.springprojectebike.service.test.TestService;
import be.kdg.springprojectebike.service.user.CustomerService;
import be.kdg.springprojectebike.service.user.TechnicianService;
import be.kdg.springprojectebike.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/technician/tests")
@RequiredArgsConstructor
public class TechnicianTestController {

    //Services
    private final TestService testService;
    private final TechnicianService technicianService;
    private final CustomerService customerService;


    @GetMapping
    public ModelAndView technicianTests(@AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("tests/test-all");

        List<Test> tests = testService.findAllTests();
        modelAndView.addObject("tests", tests);

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    // Show Create Test Form
    @GetMapping("/create")
    public ModelAndView showCreateTestForm(@AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("tests/test-create");

        List<Customer> customers = customerService.getAllCustomers(); // Fetch customers
        Technician technician = technicianService.findTechnicianById(userDetails.getId());

        modelAndView.addObject("customers", customers);
        modelAndView.addObject("technician", technician);
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    @GetMapping("/{id}")
    public ModelAndView showCreateTestForm(@PathVariable UUID id,  @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("tests/test-technician");

        Test test = testService.getTestById(id);

        modelAndView.addObject("test", test);
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }
}