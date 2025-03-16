package be.kdg.springprojectebike.controller.user;

import be.kdg.springprojectebike.domain.user.CustomUserDetails;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.service.user.TechnicianService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/technician")
@PreAuthorize("hasRole('TECHNICIAN')")
public class TechnicianController {

    private static final Logger logger = LoggerFactory.getLogger(TechnicianController.class);
    private final TechnicianService technicianService;

    public TechnicianController(TechnicianService technicianService) {
        this.technicianService = technicianService;
    }

    @GetMapping("/dashboard")
    public String technicianDashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

        Technician technician = technicianService.findTechnicianById(userDetails.getId());
        model.addAttribute("username", technician.getUsername());
        model.addAttribute("technician", technician);

        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        model.addAttribute("role", role);

        return "dashboards/technicianDashboard";
    }

    @GetMapping("/bikes")
    public String bikesPage(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

        Technician technician = technicianService.findTechnicianById(userDetails.getId());
        model.addAttribute("username", technician.getUsername());

        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        model.addAttribute("role", role);

        return "all-bikes";
    }

    @GetMapping("/bikes/add")
    public String addBikeModel(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        Technician technician = technicianService.findTechnicianById(userDetails.getId());
        model.addAttribute("username", technician.getUsername());

        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        model.addAttribute("role", role);

        return "addBikeModel";
    }
}