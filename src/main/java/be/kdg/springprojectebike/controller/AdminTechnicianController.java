package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.controller.viewmodel.AdminViewModel;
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
    public String showCreateTechnicianForm(Model model, @AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("/accounts/create-technician");

        modelAndView.addObject("profileEntity", AdminViewModel.from(adminService.findAdminById(userDetails.getId())));

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        model.addAttribute("technician", new Technician());
        return "accounts/create-technician";
    }

    @GetMapping("promote-technician")
    public String promoteTechnicianToAdmin(Model model, @AuthenticationPrincipal CustomUserDetails userDetails) {
        List<Technician> allTechnicians = userService.getAllTechnicians();

        model.addAttribute("technicians", allTechnicians);

        return "accounts/promote-technician";
    }


}
