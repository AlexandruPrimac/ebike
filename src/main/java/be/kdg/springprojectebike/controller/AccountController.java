package be.kdg.springprojectebike.controller;

import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.util.SecurityUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@Controller
@RequestMapping("/accounts")
@PreAuthorize("hasRole('TECHNICIAN')")
public class AccountController {

    @GetMapping()
    public ModelAndView viewAccounts(@AuthenticationPrincipal CustomUserDetails userDetails){
        final ModelAndView modelAndView = new ModelAndView("accounts/manage-accounts-all");

        SecurityUtils.addUserDetailsToModel(userDetails, modelAndView, "role", "username");

        return modelAndView;
    }
}
