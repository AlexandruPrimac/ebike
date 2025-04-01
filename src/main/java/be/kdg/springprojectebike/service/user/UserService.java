package be.kdg.springprojectebike.service.user;

import be.kdg.springprojectebike.webapi.dto.response.UserDto;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.domain.user.User;
import be.kdg.springprojectebike.repository.user.UserRepository;
import be.kdg.springprojectebike.webapi.dto.response.mapper.UserDtoMapper;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


/**
 * User Service to handle all users
 */
@Service
public class UserService {

    private final static Logger logger = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;

    //Mappers
    private final UserDtoMapper userDtoMapper;

    public UserService(UserRepository userRepository, UserDtoMapper userDtoMapper) {
        this.userRepository = userRepository;
        this.userDtoMapper = userDtoMapper;
    }

    /**
     * Retrieves a list of all users that the current user is authorized to view, based on their role.
     * The method filters the users according to the permissions of the currently authenticated user.
     *
     * @param userDetails The details of the currently authenticated user, including their role and authorities.
     * @return A list of {@link UserDto} objects representing the users that the current user is authorized to view.
     *         Each {@link UserDto} contains the user's details and role.
     * @see CustomUserDetails
     * @see UserDto
     */
    public List<UserDto> findAllUsersForDashboard(String name, String email, CustomUserDetails userDetails) {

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
                .map(userDtoMapper::toUserDto)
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

