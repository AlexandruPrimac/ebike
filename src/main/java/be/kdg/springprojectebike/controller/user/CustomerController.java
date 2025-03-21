package be.kdg.springprojectebike.controller.user;

import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.user.CustomerService;
import be.kdg.springprojectebike.viewmodel.user.CustomerViewModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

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
    public String customerDashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

        CustomerViewModel customerViewModel = customerService.findCustomerViewModelById(userDetails.getId());
        model.addAttribute("username", customerViewModel.getUsername());
        model.addAttribute("profileEntity", customerViewModel);

        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        model.addAttribute("role", role);

        return "dashboards/dashboard-customer";
    }

    @GetMapping("/add-bike")
    public String customerAddBike(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

        CustomerViewModel customerViewModel = customerService.findCustomerViewModelById(userDetails.getId());
        model.addAttribute("username", customerViewModel.getUsername());
        model.addAttribute("customer", customerViewModel);

        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        model.addAttribute("role", role);

        return "customer-bikes/customer-bike-add";
    }
}