package be.kdg.springprojectebike.controller.user;

import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.service.bike.BikeService;
import be.kdg.springprojectebike.service.user.TechnicianService;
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

import java.util.UUID;

@Controller
@RequestMapping("/technician")
@PreAuthorize("hasRole('TECHNICIAN')")
public class TechnicianController {

    private static final Logger logger = LoggerFactory.getLogger(TechnicianController.class);

    private final TechnicianService technicianService;
    private final BikeService bikeService;

    //Temp
    private final BikeMapper bikeMapper;

    public TechnicianController(TechnicianService technicianService, BikeService bikeService, BikeMapper bikeMapper) {
        this.technicianService = technicianService;
        this.bikeService = bikeService;
        this.bikeMapper = bikeMapper;
    }

    @GetMapping("/dashboard")
    public String technicianDashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

        Technician technician = technicianService.findTechnicianById(userDetails.getId());
        model.addAttribute("username", technician.getUsername());
        model.addAttribute("profileEntity", technician);

        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        model.addAttribute("role", role);

        return "dashboards/dashboard-technician";
    }

    @GetMapping("/bikes")
    public String bikesPage(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

        Technician technician = technicianService.findTechnicianById(userDetails.getId());
        model.addAttribute("username", technician.getUsername());

        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        model.addAttribute("role", role);

        return "bike-model/bike-model-all";
    }

    @GetMapping("/bikes/add")
    public String addBikeModel(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        Technician technician = technicianService.findTechnicianById(userDetails.getId());
        model.addAttribute("username", technician.getUsername());

        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        model.addAttribute("role", role);

        return "bike-model/bike-model-add";
    }

    @GetMapping("bikes/{id}")
    public String addBikeModel(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

        //TEMP
        BikeDto bike = bikeMapper.toBikeDto(bikeService.findBikeById(id));
        model.addAttribute("bike", bike);

        model.addAttribute("customerId", userDetails.getId());

        return "bike-model/bike-model-details";
    }

    @GetMapping("bikes/{id}/edit")
    public String editBikeModel(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

        //TEMP
        BikeDto bike = bikeMapper.toBikeDto(bikeService.findBikeById(id));
        model.addAttribute("bike", bike);

        model.addAttribute("customerId", userDetails.getId());

        return "bike-model/bike-model-edit";
    }
}