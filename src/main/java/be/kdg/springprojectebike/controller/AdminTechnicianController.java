package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.user.AdminService;
import be.kdg.springprojectebike.service.user.UserService;
import be.kdg.springprojectebike.util.SecurityUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/admin-technician")
@PreAuthorize("hasRole('ADMIN') or hasRole('SUPER_ADMIN')")
public class AdminTechnicianController {

    private final UserService userService;
    private final AdminService adminService;

    public AdminTechnicianController(UserService userService, AdminService adminService) {
        this.userService = userService;
        this.adminService = adminService;
    }

    @GetMapping("/create-technician")
    public ModelAndView showCreateTechnicianForm(Model model, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("accounts/create-technician");

        model.addAttribute("technician", new Technician());

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }

    @GetMapping("promote-technician")
    public ModelAndView promoteTechnicianToAdmin(Model model, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("accounts/promote-technician");

        List<Technician> allTechnicians = userService.getAllTechnicians();

        model.addAttribute("technicians", allTechnicians);

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }


}
