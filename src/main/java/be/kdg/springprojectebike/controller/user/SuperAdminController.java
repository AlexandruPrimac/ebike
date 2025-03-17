package be.kdg.springprojectebike.controller.user;

import be.kdg.springprojectebike.domain.user.CustomUserDetails;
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

    @GetMapping("/dashboard")
    public String customerDashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        model.addAttribute("role", role);

        return "dashboards/superAdminDashboard";
    }

}