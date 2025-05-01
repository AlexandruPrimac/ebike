package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.*;
import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.user.Admin;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.bike.BikeService;
import be.kdg.springprojectebike.service.user.AdminService;
import be.kdg.springprojectebike.util.SecurityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AdminController.class);

    private final AdminService adminService;

    private final BikeService bikeService;

    public AdminController(AdminService adminService, BikeService bikeService) {
        this.adminService = adminService;
        this.bikeService = bikeService;
    }

    @GetMapping("/dashboard")
    public ModelAndView adminDashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

        final ModelAndView modelAndView = new ModelAndView("dashboards/dashboard-admin");

        modelAndView.addObject("profileEntity", AdminViewModel.from(adminService.findAdminById(userDetails.getId())));

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    @GetMapping("/bikes")
    public ModelAndView bikesPage(@AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("bike-model/bike-model-all");

        modelAndView.addObject("profileEntity", AdminViewModel.from(adminService.findAdminById(userDetails.getId())));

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

    @GetMapping("/bikes/{id}/edit")
    public ModelAndView editBikeModel(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("bike-model/bike-model-edit");

        Bike bike = bikeService.findBikeById(id);
        modelAndView.addObject("bike", BikeViewModel.from(bike));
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
