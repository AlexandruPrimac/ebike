package be.kdg.springprojectebike.service.user;

import be.kdg.springprojectebike.domain.user.Admin;
import be.kdg.springprojectebike.exceptions.UserNotFoundException;
import be.kdg.springprojectebike.repository.admin.AdminRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Admin Service that handles all user information about admins.
 */
@Service
public class AdminService {

    private static final Logger logger = LoggerFactory.getLogger(AdminService.class);

    private final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    /**
     * Finds an admin by their unique UUID.
     *
     * @param id The UUID of the admin to find.
     * @return The found Admin object.
     * @throws UserNotFoundException If no admin with the given UUID is found.
     */
    public Admin findAdminById(UUID id) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("User not found with uuid: {}", id);
                    return new UserNotFoundException("User not found with uuid: " + id);
                });

        logger.info("Admin: {}", admin);
        return admin;
    }

    /**
     * Retrieves a list of all Admins from the database.
     *
     * @return A list of all Admin objects.
     */
    public List<Admin> findAllTechnicians() {
        List<Admin> admins = adminRepository.findAll();
        logger.info("Successfully retrieved all Admin with count: {}", admins.size());
        return admins;
    }
}
