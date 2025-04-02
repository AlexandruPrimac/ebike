package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.AdminViewModel;
import be.kdg.springprojectebike.domain.user.Admin;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.user.AdminService;
import be.kdg.springprojectebike.util.SecurityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AdminController.class);

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/dashboard")
    public ModelAndView adminDashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

        final ModelAndView modelAndView = new ModelAndView("dashboards/dashboard-admin");

        modelAndView.addObject("profileEntity", AdminViewModel.from(adminService.findAdminById(userDetails.getId())));
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

}
