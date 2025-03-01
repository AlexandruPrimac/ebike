package be.kdg.springprojectebike.service.user;

import be.kdg.springprojectebike.api.dto.TechnicianDTO;
import be.kdg.springprojectebike.api.dto.UserDTO;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.exceptions.UserNotFoundException;
import be.kdg.springprojectebike.repository.user.TechnicianRepository;
import be.kdg.springprojectebike.util.FieldUpdateUtil;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.UUID;


/**
 * Technician Service that handles all user information about technicians.
 */
@Service
public class TechnicianService {

    private static final Logger logger = LoggerFactory.getLogger(TechnicianService.class.getName());

    private final ModelMapper modelMapper;
    private final TechnicianRepository technicianRepository;
    private final PasswordEncoder passwordEncoder;


    public TechnicianService(ModelMapper modelMapper, TechnicianRepository technicianRepository, PasswordEncoder passwordEncoder) {
        this.modelMapper = modelMapper;
        this.technicianRepository = technicianRepository;
        this.passwordEncoder = passwordEncoder;
    }


    /**
     * Finds a technician by their unique UUID.
     *
     * @param id The UUID of the technician to find.
     * @return The found Technician object.
     * @throws UserNotFoundException If no technician with the given UUID is found.
     */
    public Technician findTechnicianById(UUID id) {
        Technician technician = technicianRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("User not found with uuid: {}", id);
                    return new UserNotFoundException("User not found with uuid: " + id);
                });

        logger.info("Technician: {}", technician);
        return technician;
    }

    /**
     * Retrieves a list of all technicians from the database.
     *
     * @return A list of all Technician objects.
     */
    public List<UserDTO> findAllTechnicians(String name, String email) {
        List<Technician> technicians;

        if (name != null && !name.isEmpty() && email != null && !email.isEmpty()) {
            technicians = technicianRepository.findByFirstNameContainingIgnoreCaseAndEmailContainingIgnoreCase(name, email);
        } else if (name != null && !name.isEmpty()) {
            technicians = technicianRepository.findByFirstNameContainingIgnoreCase(name);
        } else if (email != null && !email.isEmpty()) {
            technicians = technicianRepository.findByEmailContainingIgnoreCase(email);
        } else {
            technicians = technicianRepository.findAll();
        }
        logger.info("Successfully retrieved all Technicians with count: {}", technicians.size());
        return technicians.stream()
                .map(customer -> modelMapper.map(customer, UserDTO.class))
                .toList();
    }

    /**
     * creates a technician
     * @param technicianDTO
     * @return
     */
    public Technician createTechnician(TechnicianDTO technicianDTO) {
        Technician technician = new Technician();
        technician.setUsername(technicianDTO.getUsername());
        technician.setEmail(technicianDTO.getEmail());
        technician.setPassword(passwordEncoder.encode(technicianDTO.getPassword()));

        return technicianRepository.save(technician);
    }

    /**
     * Updates a technician's details.
     * @param id Technician UUID
     * @param technicianDTO Updated fields
     * @return Updated Technician
     * @throws UserNotFoundException If technician is not found
     */
    public Technician updateTechnician(UUID id, TechnicianDTO technicianDTO) {
        Technician technician = technicianRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Technician not found with ID: " + id));


        FieldUpdateUtil.updateFieldIfNotNull(technicianDTO.getUsername(), technician::setUsername);
        FieldUpdateUtil.updateFieldIfNotNull(technicianDTO.getEmail(), technician::setEmail);

        if (StringUtils.hasText(technicianDTO.getPassword())) {
            technician.setPassword(passwordEncoder.encode(technicianDTO.getPassword()));
        }


        logger.info("Technician updated successfully: {}", technician);
        return technicianRepository.save(technician);
    }
}
