package be.kdg.springprojectebike.util;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.servlet.ModelAndView;

public final class SecurityUtils {

    // Prevent instantiation
    private SecurityUtils() {}

    public static void addUserDetailsToModel(UserDetails userDetails, ModelAndView model, String roleAttribute, String usernameAttribute) {
        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        model.addObject(roleAttribute != null ? roleAttribute : "role", role);
        model.addObject(usernameAttribute != null ? usernameAttribute : "username", userDetails.getUsername());
    }
}