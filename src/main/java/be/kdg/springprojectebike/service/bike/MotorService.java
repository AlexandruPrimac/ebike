package be.kdg.springprojectebike.service.bike;

import be.kdg.springprojectebike.domain.bike.Motor;
import be.kdg.springprojectebike.repository.bike.MotorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MotorService {

    private final static Logger logger = LoggerFactory.getLogger(MotorService.class);
    private final MotorRepository motorRepository;

    public MotorService(MotorRepository motorRepository) {
        this.motorRepository = motorRepository;
    }

    /**
     * Retrieves a list of all Motors from the database.
     *
     * @return A list of all Motor objects.
     */
    public List<Motor> findAll() {
        final List<Motor> motors = motorRepository.findAll();
        logger.info("Successfully retrieved all Motors with count: {}", motors.size());

        return motors;
    }
}
