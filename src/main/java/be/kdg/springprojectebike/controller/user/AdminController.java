package be.kdg.springprojectebike.controller.user;

import be.kdg.springprojectebike.domain.user.Admin;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.user.AdminService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private static final Logger logger = LoggerFactory.getLogger(AdminController.class);

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/dashboard")
    public String adminDashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        Admin admin = adminService.findAdminById(userDetails.getId());

        model.addAttribute("username", admin.getUsername());
        model.addAttribute("profileEntity", admin);
        model.addAttribute("role", role);

        return "dashboards/dashboard-admin";
    }

}
