package be.kdg.springprojectebike.controller.user;

import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.domain.user.SuperAdmin;
import be.kdg.springprojectebike.service.user.SuperAdminService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/super-admin")
@PreAuthorize("hasRole('SUPER_ADMIN')")
public class SuperAdminController {

    private final SuperAdminService superAdminService;

    public SuperAdminController(SuperAdminService superAdminService) {
        this.superAdminService = superAdminService;
    }

    @GetMapping("/dashboard")
    public String customerDashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        SuperAdmin superadmin = superAdminService.findSuperAdminById(userDetails.getId());

        model.addAttribute("username", superadmin.getUsername());
        model.addAttribute("profileEntity", superadmin);
        model.addAttribute("role", role);

        return "dashboards/dashboard-super-admin";
    }

}