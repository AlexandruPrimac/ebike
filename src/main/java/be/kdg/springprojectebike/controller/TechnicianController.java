package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.BikeViewModel;
import be.kdg.springprojectebike.controller.viewmodel.GearSystemViewModel;
import be.kdg.springprojectebike.controller.viewmodel.MotorViewModel;
import be.kdg.springprojectebike.controller.viewmodel.TechnicianViewModel;
import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.bike.BikeService;
import be.kdg.springprojectebike.service.user.TechnicianService;
import be.kdg.springprojectebike.util.SecurityUtils;
import be.kdg.springprojectebike.webapi.dto.response.BikeDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.BikeMapper;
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
@RequestMapping("/technician")
@PreAuthorize("hasRole('TECHNICIAN')")
public class TechnicianController {

    private static final Logger logger = LoggerFactory.getLogger(TechnicianController.class);

    private final TechnicianService technicianService;
    private final BikeService bikeService;

    public TechnicianController(TechnicianService technicianService, BikeService bikeService) {
        this.technicianService = technicianService;
        this.bikeService = bikeService;
    }

    @GetMapping("/dashboard")
    public ModelAndView technicianDashboard(@AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("dashboards/dashboard-technician");

        modelAndView.addObject("profileEntity", TechnicianViewModel.from(technicianService.findTechnicianById(userDetails.getId())));
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

}