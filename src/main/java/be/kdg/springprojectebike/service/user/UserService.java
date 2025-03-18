package be.kdg.springprojectebike.service.user;

import be.kdg.springprojectebike.api.dto.TechnicianDTO;
import be.kdg.springprojectebike.api.dto.UserDTO;
import be.kdg.springprojectebike.domain.user.CustomUserDetails;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.domain.user.User;
import be.kdg.springprojectebike.repository.user.UserRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


/**
 * User Service to handle all users
 */
@Service
public class UserService {

    private final static Logger logger = LoggerFactory.getLogger(UserService.class);

    private final ModelMapper modelMapper;
    private final UserRepository userRepository;

    public UserService(ModelMapper modelMapper, UserRepository userRepository) {
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;
    }

    /**
     * Retrieves a list of all users that the current user is authorized to view, based on their role.
     * The method filters the users according to the permissions of the currently authenticated user.
     *
     * @param userDetails The details of the currently authenticated user, including their role and authorities.
     * @return A list of {@link UserDTO} objects representing the users that the current user is authorized to view.
     *         Each {@link UserDTO} contains the user's details and role.
     * @see CustomUserDetails
     * @see UserDTO
     */
    public List<UserDTO> findAllUsersForDashboard(String name, String email, CustomUserDetails userDetails) {

        String currentUserRole = userDetails.getAuthorities().iterator().next().getAuthority();
        logger.info("Current user role: {}", currentUserRole);


        List<User> users;

        if (name != null && !name.isEmpty() && email != null && !email.isEmpty()) {
            users = userRepository.findByFirstNameContainingIgnoreCaseAndEmailContainingIgnoreCase(name, email);
        } else if (name != null && !name.isEmpty()) {
            users = userRepository.findByFirstNameContainingIgnoreCase(name);
        } else if (email != null && !email.isEmpty()) {
            users = userRepository.findByEmailContainingIgnoreCase(email);
        } else {
            users = userRepository.findAll();
        }

        logger.info("Successfully retrieved all Users with count: {}", users.size());

        return users.stream()
                .filter(user -> canViewUser(currentUserRole, user.getRole()))
                .map(user -> {
                    UserDTO userDTO = modelMapper.map(user, UserDTO.class);
                    userDTO.setRole(user.getRole());
                    return userDTO;
                })
                .collect(Collectors.toList());
    }

    private boolean canViewUser(String currentUserRole, String targetUserRole) {

        return switch (currentUserRole) {
            case "ROLE_SUPER_ADMIN" -> true;
            case "ROLE_ADMIN" ->
                    targetUserRole.equals("ADMIN") || targetUserRole.equals("TECHNICIAN") || targetUserRole.equals("CUSTOMER");
            case "ROLE_TECHNICIAN" -> targetUserRole.equals("TECHNICIAN") || targetUserRole.equals("CUSTOMER");
            default -> false;
        };
    }

}

