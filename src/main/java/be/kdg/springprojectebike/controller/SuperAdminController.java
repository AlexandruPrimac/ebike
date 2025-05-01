package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.*;
import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.bike.BikeService;
import be.kdg.springprojectebike.service.user.SuperAdminService;
import be.kdg.springprojectebike.util.SecurityUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.UUID;

@Controller
@RequestMapping("/super-admin")
@PreAuthorize("hasRole('SUPER_ADMIN')")
public class SuperAdminController {

    private final SuperAdminService superAdminService;

    private final BikeService bikeService;

    public SuperAdminController(SuperAdminService superAdminService, BikeService bikeService) {
        this.superAdminService = superAdminService;
        this.bikeService = bikeService;
    }

    @GetMapping("/dashboard")
    public ModelAndView customerDashboard(@AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("dashboards/dashboard-super-admin");

        modelAndView.addObject("profileEntity", SuperAdminViewModel.from(superAdminService.findSuperAdminById(userDetails.getId())));
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    @GetMapping("/bikes")
    public ModelAndView bikesPage(@AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("bike-model/bike-model-all");

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");
        return modelAndView;
    }

    @GetMapping("/bikes/{id}")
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

    @GetMapping("/accounts")
    public ModelAndView viewAccounts(@AuthenticationPrincipal CustomUserDetails userDetails){
        final ModelAndView modelAndView = new ModelAndView("accounts/manage-accounts-all");

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

}