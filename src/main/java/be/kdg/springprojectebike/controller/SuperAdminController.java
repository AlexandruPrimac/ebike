package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.SuperAdminViewModel;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.user.SuperAdminService;
import be.kdg.springprojectebike.util.SecurityUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/super-admin")
@PreAuthorize("hasRole('SUPER_ADMIN')")
public class SuperAdminController {

    private final SuperAdminService superAdminService;

    public SuperAdminController(SuperAdminService superAdminService) {
        this.superAdminService = superAdminService;
    }

    @GetMapping("/dashboard")
    public ModelAndView customerDashboard(@AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("dashboards/dashboard-super-admin");

        modelAndView.addObject("profileEntity", SuperAdminViewModel.from(superAdminService.findSuperAdminById(userDetails.getId())));
        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

}