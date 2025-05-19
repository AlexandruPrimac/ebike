package be.kdg.springprojectebike.service.user;

import be.kdg.springprojectebike.controller.viewmodel.TechnicianViewModel;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.exceptions.NotFoundException;
import be.kdg.springprojectebike.repository.user.TechnicianRepository;
import be.kdg.springprojectebike.util.FieldUpdateUtil;
import be.kdg.springprojectebike.webapi.dto.request.add.AddTechnicianDto;
import be.kdg.springprojectebike.webapi.dto.request.put.PutTechnicianDto;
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

    private final TechnicianRepository technicianRepository;
    private final PasswordEncoder passwordEncoder;


    public TechnicianService(TechnicianRepository technicianRepository, PasswordEncoder passwordEncoder) {
        this.technicianRepository = technicianRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Finds a technician by their unique UUID.
     *
     * @param id The UUID of the technician to find.
     * @return The found Technician object.
     * @throws NotFoundException If no technician with the given UUID is found.
     */
    public Technician findTechnicianById(UUID id) {
        Technician technician = technicianRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("User not found with uuid: {}", id);
                    return new NotFoundException("User not found with uuid: " + id);
                });

        logger.info("Technician: {}", technician);
        return technician;
    }

    /**
     * Retrieves a list of all technicians from the database.
     *
     * @return A list of all Technician objects.
     */
    public List<Technician> findAllTechnicians(String name, String email) {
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
        return technicians;
    }

    /**
     * creates a technician
     *
     * @param addTechnicianDto
     * @return
     */
    public Technician createTechnician(AddTechnicianDto addTechnicianDto) {
        Technician technician = new Technician();
        technician.setUsername(addTechnicianDto.username());
        technician.setFirstName(addTechnicianDto.firstName());
        technician.setLastName(addTechnicianDto.lastName());
        technician.setEmail(addTechnicianDto.email());
        technician.setPassword(passwordEncoder.encode(addTechnicianDto.password()));

        return technicianRepository.save(technician);
    }

    /**
     * Updates a technician's details.
     *
     * @param id               Technician UUID
     * @param putTechnicianDto Updated fields
     * @return Updated Technician
     * @throws NotFoundException If technician is not found
     */
    public Technician updateTechnician(UUID id, PutTechnicianDto putTechnicianDto) {
        Technician technician = technicianRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Technician not found with ID: " + id));


        FieldUpdateUtil.updateFieldIfNotNull(putTechnicianDto.username(), technician::setUsername);
        FieldUpdateUtil.updateFieldIfNotNull(putTechnicianDto.email(), technician::setEmail);

        String password = putTechnicianDto.password();

        if (StringUtils.hasText(password)) {
            technician.setPassword(passwordEncoder.encode(password));
        }


        logger.info("Technician updated successfully: {}", technician);
        return technicianRepository.save(technician);
    }

    public List<TechnicianViewModel> getAllTechnicians() {
        return technicianRepository.findAll().stream()
                .map(TechnicianViewModel::from)
                .toList();
    }

    public Technician add(String username, String firstName, String lastName, String email, String password) {
        Technician technician = new Technician();
        logger.info("Adding user: {}", technician);
        technician.setUsername(username);
        technician.setFirstName(firstName);
        technician.setLastName(lastName);
        technician.setEmail(email);
        technician.setPassword(passwordEncoder.encode(password));
        return technicianRepository.save(technician);
    }
}
