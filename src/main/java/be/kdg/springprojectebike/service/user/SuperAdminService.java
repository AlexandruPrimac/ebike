package be.kdg.springprojectebike.service.user;

import be.kdg.springprojectebike.api.dto.UserDTO;
import be.kdg.springprojectebike.domain.user.SuperAdmin;
import be.kdg.springprojectebike.exceptions.UserNotFoundException;
import be.kdg.springprojectebike.repository.user.SuperAdminRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class SuperAdminService {

    private final static Logger logger = LoggerFactory.getLogger(SuperAdminService.class.getName());

    private final ModelMapper modelMapper;
    private final SuperAdminRepository superAdminRepository;

    public SuperAdminService(ModelMapper modelMapper, SuperAdminRepository superAdminRepository) {
        this.modelMapper = modelMapper;
        this.superAdminRepository = superAdminRepository;
    }

    /**
     * Finds a superadmin by their unique UUID.
     *
     * @param id The UUID of the superadmin to find.
     * @return The found SuperAdmin object.
     * @throws UserNotFoundException If no superadmin with the given UUID is found.
     */
    public SuperAdmin findSuperAdminById(UUID id) {
        SuperAdmin superAdmin = superAdminRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("SuperAdmin not found with uuid: {}", id);
                    return new UserNotFoundException("SuperAdmin not found with uuid: " + id);
                });

        logger.info("SuperAdmin: {}", superAdmin);
        return superAdmin;
    }

    /**
     * Retrieves a list of all superadmins from the database.
     *
     * @return A list of all SuperAdmin objects.
     */
    public List<UserDTO> findAllSuperAdmins(String name, String email) {
        List<SuperAdmin> superAdmins;

        if (name != null && !name.isEmpty() && email != null && !email.isEmpty()) {
            superAdmins = superAdminRepository.findByFirstNameContainingIgnoreCaseAndEmailContainingIgnoreCase(name, email);
        } else if (name != null && !name.isEmpty()) {
            superAdmins = superAdminRepository.findByFirstNameContainingIgnoreCase(name);
        } else if (email != null && !email.isEmpty()) {
            superAdmins = superAdminRepository.findByEmailContainingIgnoreCase(email);
        } else {
            superAdmins = superAdminRepository.findAll();
        }

        logger.info("Successfully retrieved all SuperAdmins with count: {}", superAdmins.size());

        return superAdmins.stream()
                .map(customer -> modelMapper.map(customer, UserDTO.class))
                .toList();
    }

}
