package be.kdg.springprojectebike.util;

import be.kdg.springprojectebike.domain.user.CustomUserDetails;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.UUID;

@Component
public class AuthComponent {

    /**
     * Checks if the authenticated user has permission to access or modify the resource.
     * The permission is granted if the user is an Admin or Super Admin or if the user is modifying their own resource.
     *
     * @param userDetails The authenticated user's details.
     * @param resourceId The ID of the resource being accessed or modified.
     * @return true if the authenticated user has permission, false otherwise.
     */
    public boolean hasPermission(CustomUserDetails userDetails, UUID resourceId) {
        if (isAdminOrSuperAdmin(userDetails.getAuthorities())) {
            return true;
        }

        return userDetails.getId().equals(resourceId);
    }

    /**
     * Checks if the authenticated user has permission to access or modify the resource.
     * The permission is granted if the user is a Technician, Admin or Super Admin or if the user is modifying their own resource.
     *
     * @param userDetails The authenticated user's details.
     * @param resourceId The ID of the resource being accessed or modified.
     * @return true if the authenticated user has permission, false otherwise.
     */
    public boolean hasPermissionWithTechnician(CustomUserDetails userDetails, UUID resourceId) {
        if(isTechnicianOrHigher(userDetails.getAuthorities())) {
            return true;
        }

        return userDetails.getId().equals(resourceId);
    }


    /**
     * Checks if the authenticated user has permission to access or modify the resource
     * with the condition that the user must be a Technician or higher.
     *
     * @param userDetails The authenticated user's details.
     * @return true if the user has Technician or higher role, false otherwise.
     */
    public boolean hasPermissionTechnician(CustomUserDetails userDetails) {
        return isTechnicianOrHigher(userDetails.getAuthorities());
    }

    /**
     * Checks if the authenticated user has permission to access or modify the resource
     * with the condition that the user must be an Admin or higher.
     *
     * @param userDetails The authenticated user's details.
     * @return true if the user has Admin or higher role, false otherwise.
     */
    public boolean hasPermissionAdmin(CustomUserDetails userDetails) {
        return isAdminOrSuperAdmin(userDetails.getAuthorities());
    }

    /**
     * Checks if the authenticated user has permission to access or modify the resource
     * with the condition that the user must be a Super Admin only.
     *
     * @param userDetails The authenticated user's details.
     * @return true if the user has the Super Admin role, false otherwise.
     */
    public boolean hasPermissionSuper(CustomUserDetails userDetails) {
        return hasRole(userDetails.getAuthorities(), "ROLE_SUPER_ADMIN");
    }

    /**
     * Checks if the authenticated user has the Admin or Super Admin role.
     *
     * @param authorities The user's authorities (roles).
     * @return true if the user has Admin or Super Admin role, false otherwise.
     */
    private boolean isAdminOrSuperAdmin(Collection<? extends GrantedAuthority> authorities) {
        return hasRole(authorities, "ROLE_ADMIN") || hasRole(authorities, "ROLE_SUPER_ADMIN");
    }

    private boolean isTechnicianOrHigher(Collection<? extends GrantedAuthority> authorities) {
        return hasRole(authorities, "ROLE_TECHNICIAN") || isAdminOrSuperAdmin(authorities);
    }

    /**
     * Helper method to check if a user has a specific role.
     *
     * @param authorities The user's authorities (roles).
     * @param role The role to check.
     * @return true if the user has the specified role, false otherwise.
     */
    private boolean hasRole(Collection<? extends GrantedAuthority> authorities, String role) {
        return authorities.stream()
                .anyMatch(authority -> authority.getAuthority().equals(role));
    }
}
