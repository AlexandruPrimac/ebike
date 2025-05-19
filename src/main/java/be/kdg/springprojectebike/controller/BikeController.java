package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.BikeViewModel;
import be.kdg.springprojectebike.controller.viewmodel.GearSystemViewModel;
import be.kdg.springprojectebike.controller.viewmodel.MotorViewModel;
import be.kdg.springprojectebike.controller.viewmodel.TechnicianViewModel;
import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.bike.BikeService;
import be.kdg.springprojectebike.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.UUID;

@Slf4j
@RequestMapping("/bikes")
@Controller
@RequiredArgsConstructor
public class BikeController {

    private final BikeService bikeService;

    @GetMapping()
    public ModelAndView bikesPage(@AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("bike-model/bike-model-all");

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        // Fetch dynamic filter values from service
        modelAndView.addObject("brands", bikeService.findAllUniqueBrands());
        modelAndView.addObject("models", bikeService.findAllUniqueModels());
        modelAndView.addObject("driveTypes", bikeService.findAllUniqueDriveTypes());

        return modelAndView;
    }

    @GetMapping("/add")
    public ModelAndView addBikeModel(@AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("bike-model/bike-model-add");

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");
        return modelAndView;
    }

    @GetMapping("/{id}")
    public ModelAndView showBikeDetails(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("bike-model/bike-model-details");

        Bike bike = bikeService.findBikeById(id);
        modelAndView.addObject("bike", BikeViewModel.from(bike));
        modelAndView.addObject("motor", MotorViewModel.from(bike.getMotor()));
        modelAndView.addObject("gearSystem", GearSystemViewModel.from(bike.getGearSystem()));
        modelAndView.addObject("technician", TechnicianViewModel.from((Technician) bike.getCreatedBy()));


        modelAndView.addObject("customerId", userDetails.getId());
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    @GetMapping("/{id}/edit")
    public ModelAndView editBikeModel(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("bike-model/bike-model-edit");

        Bike bike = bikeService.findBikeById(id);
        modelAndView.addObject("bike", BikeViewModel.from(bike));
        modelAndView.addObject("customerId", userDetails.getId());
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }
}
