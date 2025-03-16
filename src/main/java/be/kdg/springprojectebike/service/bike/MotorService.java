package be.kdg.springprojectebike.service.bike;

import be.kdg.springprojectebike.api.dto.BikeDTO;
import be.kdg.springprojectebike.api.dto.MotorDTO;
import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.bike.Motor;
import be.kdg.springprojectebike.repository.bike.MotorRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MotorService {

    private final static Logger logger = LoggerFactory.getLogger(MotorService.class);

    private final MotorRepository motorRepository;
    private final ModelMapper modelMapper;

    public MotorService(MotorRepository motorRepository, ModelMapper modelMapper) {
        this.motorRepository = motorRepository;
        this.modelMapper = modelMapper;
    }

    /**
     * Retrieves a list of all Motors from the database.
     *
     * @return A list of all Motor objects.
     */
    public List<MotorDTO> findAll() {
        List<Motor> motors = motorRepository.findAll();

        logger.info("Successfully retrieved all Motors with count: {}", motors.size());

        return motors.stream()
                .map(motor -> modelMapper.map(motor, MotorDTO.class))
                .toList();
    }
}
