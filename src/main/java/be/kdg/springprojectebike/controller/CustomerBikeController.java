package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.bike.CustomerBikeService;
import be.kdg.springprojectebike.util.AuthComponent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.UUID;

@Controller
@RequestMapping("/customer-bikes")
public class CustomerBikeController {

    private final static Logger LOGGER = LoggerFactory.getLogger(CustomerBikeController.class);

    private final CustomerBikeService customerBikeService;
    private final AuthComponent authComponent;

    public CustomerBikeController(CustomerBikeService customerBikeService, AuthComponent authComponent) {
        this.customerBikeService = customerBikeService;
        this.authComponent = authComponent;
    }

    @GetMapping("/{id}")
    public String customerBikePageById(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

        CustomerBike customerBike = customerBikeService.findById(id);

        if (!authComponent.hasPermission(userDetails, customerBike.getCustomer().getUuid())) {
            return "error/access-denied";
        }

        model.addAttribute("username", userDetails.getUsername());
        model.addAttribute("bike", customerBike);
        model.addAttribute("customerId", userDetails.getId());
        return "customer-bikes/customer-bike-details";
    }

    @GetMapping("/{id}/edit")
    public String customerEditBike(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

        CustomerBike customerBike = customerBikeService.findById(id);

        if (!authComponent.hasPermission(userDetails, customerBike.getCustomer().getUuid())) {
            return "error/access-denied";
        }

        model.addAttribute("username", userDetails.getUsername());
        model.addAttribute("customerId", userDetails.getId());
        model.addAttribute("bike", customerBike);
        return "customer-bikes/customer-bike-edit";
    }
}
