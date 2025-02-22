package be.kdg.springprojectebike.service.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import java.io.IOException;

/***
 * CustomAuthenticationSuccessHandler is used to define the behavior after a successful login.
 * It implements AuthenticationSuccessHandler from Spring Security to customize the redirect logic.
 */
@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, FilterChain chain, Authentication authentication) throws IOException, ServletException {
        AuthenticationSuccessHandler.super.onAuthenticationSuccess(request, response, chain, authentication);
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException {

        String role = AuthorityUtils.authorityListToSet(authentication.getAuthorities())
                .stream()
                .findFirst()
                .orElse("ROLE_CUSTOMER");

        switch (role) {
            case "ROLE_SUPER_ADMIN":
                response.sendRedirect("/super-admin/dashboard");
                break;
            case "ROLE_ADMIN":
                response.sendRedirect("/admin/dashboard");
                break;
            case "ROLE_TECHNICIAN":
                response.sendRedirect("/technician/dashboard");
                break;
            default:
                response.sendRedirect("/customer/dashboard");
                break;
        }
    }
}
