package be.kdg.springprojectebike.service.user;

import be.kdg.springprojectebike.domain.user.Admin;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.domain.user.User;
import be.kdg.springprojectebike.repository.test.TestRepository;
import be.kdg.springprojectebike.repository.user.UserRepository;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.webapi.dto.response.UserDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.UserMapper;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


/**
 * User Service to handle all users
 */
@Service
public class UserService {

    private final static Logger logger = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final TestRepository testRepository;
    private final PasswordEncoder passwordEncoder;

    //Mappers
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, TestRepository testRepository, PasswordEncoder passwordEncoder, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.testRepository = testRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }

    /**
     * Retrieves a list of all users that the current user is authorized to view, based on their role.
     * The method filters the users according to the permissions of the currently authenticated user.
     *
     * @param userDetails The details of the currently authenticated user, including their role and authorities.
     * @return A list of {@link UserDto} objects representing the users that the current user is authorized to view.
     * Each {@link UserDto} contains the user's details and role.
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
                .map(userMapper::toUserDto)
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

    public void save(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);
    }

    @Transactional
    public Admin promoteTechnicianToAdmin(UUID technicianId) {
        User user = userRepository.findById(technicianId)
                .orElseThrow(() -> new IllegalArgumentException("Technician not found"));

        if (!(user instanceof Technician technician)) {
            throw new IllegalStateException("User is not a technician");
        }

        // Create new Admin entity with the same information as the technician account
        Admin admin = new Admin();
        admin.setUsername(technician.getUsername());
        admin.setEmail(technician.getEmail());
        admin.setPassword(technician.getPassword());
        admin.setFirstName(technician.getFirstName());
        admin.setLastName(technician.getLastName());

        // Transfer related bikes if needed
        admin.setBikes(new ArrayList<>(technician.getBikes()));

        // Save the new admin first (to avoid orphan issues)
        userRepository.save(admin);

        testRepository.clearTechnicianReference(technicianId);

        // Delete the old technician
        userRepository.delete(technician);

        return admin;
    }

    public List<Technician> getAllTechnicians() {
        return userRepository.findAll().stream()
                .filter(user -> user instanceof Technician)
                .map(user -> (Technician) user)
                .collect(Collectors.toList());
    }
}

