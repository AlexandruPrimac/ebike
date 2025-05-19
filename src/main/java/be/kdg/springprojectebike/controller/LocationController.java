package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.domain.location.Location;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.location.LocationService;
import be.kdg.springprojectebike.util.SecurityUtils;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @GetMapping("/location-all")
    public ModelAndView showLocationsPage(@AuthenticationPrincipal CustomUserDetails customUserDetails) {
        final ModelAndView modelAndView = new ModelAndView("locations/location-all");
        List<Location> locations = locationService.findAll();

        modelAndView.addObject("locations", locations);
        SecurityUtils.addUserDetailsToModel(customUserDetails, modelAndView, "role", "username");
        return modelAndView;
    }

    @GetMapping("/location/create")
    public ModelAndView createLocationPage(@AuthenticationPrincipal CustomUserDetails customUserDetails) {
        final ModelAndView modelAndView = new ModelAndView("locations/location-create");
        List<Location> locations = locationService.findAll();

        modelAndView.addObject("locations", locations);
        SecurityUtils.addUserDetailsToModel(customUserDetails, modelAndView, "role", "username");
        return modelAndView;
    }
}
