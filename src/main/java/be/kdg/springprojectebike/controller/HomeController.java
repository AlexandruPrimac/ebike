package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.location.LocationService;
import be.kdg.springprojectebike.util.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    private final LocationService locationService;

    @Autowired
    public HomeController(LocationService locationService) {
        this.locationService = locationService;
    }

    @GetMapping("/")
    public ModelAndView showHomePage(@AuthenticationPrincipal CustomUserDetails userDetails) {
        final ModelAndView modelAndView = new ModelAndView("index");

        if (userDetails != null) {
            SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");
        } else {
            modelAndView.addObject("username", "Guest");
            modelAndView.addObject("roles", "None");
        }

        // 🆕 Add locations to the model
        modelAndView.addObject("locations", locationService.findAll());

        return modelAndView;
    }
}
