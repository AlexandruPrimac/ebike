package be.kdg.springprojectebike.service.user;

import be.kdg.springprojectebike.api.dto.TechnicianDTO;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.repository.user.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


/**
 * Add Note
 */
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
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

        return userRepository.save(technician);
    }
}

