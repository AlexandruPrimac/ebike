package be.kdg.springprojectebike.service.user;

import be.kdg.springprojectebike.domain.user.CustomUserDetails;
import be.kdg.springprojectebike.domain.user.User;
import be.kdg.springprojectebike.exceptions.UserNotFoundException;
import be.kdg.springprojectebike.repository.user.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Custom service implementation of UserDetailsService that loads user details from the database.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger logger = LoggerFactory.getLogger(CustomUserDetailsService.class);

    private final UserRepository userRepository;

    /**
     * Constructor injection for UserRepository to access user data.
     *
     * @param userRepository the repository for interacting with the User entity
     */
    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Loads a user from the database using the provided username.
     *
     * @param username the username of the user to load
     * @return the UserDetails object containing the user's credentials and roles
     * @throws UsernameNotFoundException if the user with the provided username doesn't exist
     */
    @Override
    public CustomUserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        logger.debug("Fetching user details for username: {}", username);

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    logger.error("User not found with username: {}", username);
                    return new UserNotFoundException("User not found with username: " + username);
                });

        logger.debug("User found: {} with role(s): {}", user.getUsername(), user.getRole());

        return new CustomUserDetails(
                user.getUuid(),
                user.getUsername(),
                user.getPassword(),
                "", //add Picture Later
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
        );
    }
}
