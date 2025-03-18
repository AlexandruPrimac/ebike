package be.kdg.springprojectebike.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String showHomePage(@AuthenticationPrincipal User user, Model model) {
        if (user != null) {
            // Authenticated user: send them to home.html with user details
            model.addAttribute("username", user.getUsername());
            model.addAttribute("roles", user.getAuthorities());
            return "home";
        }

        // Unauthenticated user: show index.html (landing page)
        return "index";
    }
}
