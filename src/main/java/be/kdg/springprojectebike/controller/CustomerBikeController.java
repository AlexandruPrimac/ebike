package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.BikeViewModel;
import be.kdg.springprojectebike.controller.viewmodel.CustomerBikeViewModel;
import be.kdg.springprojectebike.controller.viewmodel.GearSystemViewModel;
import be.kdg.springprojectebike.controller.viewmodel.MotorViewModel;
import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.bike.CustomerBikeService;
import be.kdg.springprojectebike.util.AuthComponent;
import be.kdg.springprojectebike.util.SecurityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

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
    public ModelAndView customerBikePageById(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {

        final ModelAndView modelAndView = new ModelAndView("customer-bikes/customer-bike-details");

        CustomerBike customerBike = customerBikeService.findById(id);


        if (!authComponent.hasPermission(userDetails, customerBike.getCustomer().getUuid())) {
            modelAndView.setViewName("error/access-denied");
            return modelAndView;
        }

        modelAndView.addObject("customerBike", CustomerBikeViewModel.from(customerBike));
        modelAndView.addObject("bike", BikeViewModel.from(customerBike.getBike()));
        modelAndView.addObject("motor", MotorViewModel.from(customerBike.getBike().getMotor()));
        modelAndView.addObject("gearSystem", GearSystemViewModel.from(customerBike.getBike().getGearSystem()));
        modelAndView.addObject("customerId", userDetails.getId());
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    @GetMapping("/{id}/edit")
    public ModelAndView customerEditBike(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("customer-bikes/customer-bike-edit");

        CustomerBike customerBike = customerBikeService.findById(id);

        if (!authComponent.hasPermission(userDetails, customerBike.getCustomer().getUuid())) {
            modelAndView.setViewName("error/access-denied");
            return modelAndView;
        }

        modelAndView.addObject("customerBike", CustomerBikeViewModel.from(customerBike));
        modelAndView.addObject("bikeId", customerBike.getBike().getUuid());
        modelAndView.addObject("customerId", userDetails.getId());
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");


        return modelAndView;
    }
}
