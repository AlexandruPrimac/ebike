package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.user.CustomerService;
import be.kdg.springprojectebike.controller.viewmodel.CustomerViewModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/customer")
@PreAuthorize("hasRole('CUSTOMER')")
public class CustomerController {

    private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/dashboard")
    public ModelAndView customerDashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        final ModelAndView modelAndView = new ModelAndView("dashboards/dashboard-customer");

        CustomerViewModel customerViewModel = CustomerViewModel.from(customerService.findCustomerById(userDetails.getId()));

        model.addAttribute("username", customerViewModel.username());
        model.addAttribute("profileEntity", customerViewModel);

        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        model.addAttribute("role", role);

        return modelAndView;
    }

    @GetMapping("/add-bike")
    public ModelAndView customerAddBike(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        final ModelAndView modelAndView = new ModelAndView("customer-bikes/customer-bike-add");


        CustomerViewModel customerViewModel = CustomerViewModel.from(customerService.findCustomerById(userDetails.getId()));

        model.addAttribute("username", customerViewModel.username());
        model.addAttribute("customer", customerViewModel);

        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        model.addAttribute("role", role);

        return modelAndView;
    }
}