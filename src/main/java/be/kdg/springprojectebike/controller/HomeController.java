package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.util.SecurityUtils;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String showHomePage(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

        if (userDetails != null) {
            SecurityUtils.addUserDetailsToModel(userDetails, model, "role", "username");
        } else {
            model.addAttribute("username", "Guest");
            model.addAttribute("roles", "None");
        }

        return "index";
    }
}
