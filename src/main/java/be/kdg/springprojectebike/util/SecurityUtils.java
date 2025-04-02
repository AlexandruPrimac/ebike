package be.kdg.springprojectebike.util;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.ui.Model;

public final class SecurityUtils {

    // Prevent instantiation
    private SecurityUtils() {}

    public static void addUserDetailsToModel(UserDetails userDetails, Model model, String roleAttribute, String usernameAttribute) {
        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        model.addAttribute(roleAttribute != null ? roleAttribute : "role", role);
        model.addAttribute(usernameAttribute != null ? usernameAttribute : "username", userDetails.getUsername());
    }
}