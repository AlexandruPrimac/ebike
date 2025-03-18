package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.domain.user.CustomUserDetails;
import be.kdg.springprojectebike.service.user.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final UserService userService;

    public HomeController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String showHomePage(@AuthenticationPrincipal CustomUserDetails user, Model model) {

        if (user != null) {
            model.addAttribute("username", user.getUsername());
            model.addAttribute("roles", user.getAuthorities());
        } else {
            model.addAttribute("username", "Guest");
            model.addAttribute("roles", "None");
        }

        return "index";
    }
}
