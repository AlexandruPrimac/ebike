package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.user.CustomerService;
import be.kdg.springprojectebike.controller.viewmodel.CustomerViewModel;
import be.kdg.springprojectebike.util.SecurityUtils;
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

        modelAndView.addObject("profileEntity", CustomerViewModel.from(customerService.findCustomerById(userDetails.getId())));
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    @GetMapping("/bikes")
    public ModelAndView customerBikes(@AuthenticationPrincipal CustomUserDetails userDetails, Model model){
        final ModelAndView modelAndView = new ModelAndView("customer-bikes/customer-bikes-all");

        modelAndView.addObject("profileEntity", CustomerViewModel.from(customerService.findCustomerById(userDetails.getId())));
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;

    }
    @GetMapping("/add-bike")
    public ModelAndView customerAddBike(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        final ModelAndView modelAndView = new ModelAndView("customer-bikes/customer-bike-add");

        modelAndView.addObject("customer", CustomerViewModel.from(customerService.findCustomerById(userDetails.getId())));
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }
}