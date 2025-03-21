package be.kdg.springprojectebike.service.bike;

import be.kdg.springprojectebike.webapi.dto.BikeDTO;
import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.bike.GearSystem;
import be.kdg.springprojectebike.domain.bike.Motor;
import be.kdg.springprojectebike.domain.user.User;
import be.kdg.springprojectebike.exceptions.NotFoundException;
import be.kdg.springprojectebike.repository.bike.BikeRepository;
import be.kdg.springprojectebike.repository.bike.GearSystemRepository;
import be.kdg.springprojectebike.repository.bike.MotorRepository;
import be.kdg.springprojectebike.repository.user.UserRepository;
import be.kdg.springprojectebike.util.FieldUpdateUtil;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BikeService {

    private final static Logger logger = LoggerFactory.getLogger(BikeService.class);

    private final UserRepository userRepository;
    private final BikeRepository bikeRepository;
    private final GearSystemRepository gearSystemRepository;
    private final MotorRepository motorRepository;
    private final ModelMapper modelMapper;

    public BikeService(UserRepository userRepository, BikeRepository bikeRepository, GearSystemRepository gearSystemRepository, MotorRepository motorRepository, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.bikeRepository = bikeRepository;
        this.gearSystemRepository = gearSystemRepository;
        this.motorRepository = motorRepository;
        this.modelMapper = modelMapper;
    }


    /**
     * Retrieves a Bike Model from the database and converts it to a BikeDTO.
     *
     * @param id the UUID of the bike model
     * @return the found BikeDTO entity
     * @throws NotFoundException if no bike is found with the given ID
     */
    public BikeDTO findBikeById(UUID id) {
        return bikeRepository.findById(id)
                .map(bike -> modelMapper.map(bike, BikeDTO.class))
                .orElseThrow(() -> {
                    String errorMessage = String.format("Bike with ID %s not found", id);
                    logger.error(errorMessage);
                    return new NotFoundException(errorMessage);
                });
    }


    /**
     * Retrieves a list of all Bike (Models) from the database.
     *
     * @return A list of all Bikes objects.
     */
    public List<BikeDTO> findAll() {
        List<Bike> bikes = bikeRepository.findAllBikesWithGearSystemAndMotor();

        logger.info("Successfully retrieved all Bikes with count: {}", bikes.size());

        return bikes.stream()
                .map(bike -> modelMapper.map(bike, BikeDTO.class))
                .toList();
    }

    /**
     * Adds a new Bike Model to the database.
     *
     * @param userId the UUID of the user adding the bike
     * @param bikeDTO the BikeDTO containing the new bike details
     * @return the newly created BikeDTO
     * @throws NotFoundException if the user, gear system, or motor is not found
     */
    public BikeDTO addBikeModel(UUID userId, BikeDTO bikeDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + userId));

        GearSystem gearSystem = gearSystemRepository.findById(bikeDTO.getGearSystemUuid())
                .orElseThrow(() -> new NotFoundException("GearSystem not found with ID: " + bikeDTO.getGearSystemUuid()));

        Motor motor = motorRepository.findById(bikeDTO.getMotorUuid())
                .orElseThrow(() -> new NotFoundException("Motor not found with ID: " + bikeDTO.getMotorUuid()));

        Bike bike = Bike.builder()
                .brandName(bikeDTO.getBrandName())
                .modelName(bikeDTO.getModelName())
                .driveType(bikeDTO.getDriveType())
                .motor(motor)
                .gearSystem(gearSystem)
                .createdBy(user)
                .build();

        bike = bikeRepository.save(bike);

        return modelMapper.map(bike, BikeDTO.class);
    }


    /**
     * Updates an existing Bike Model in the database.
     *
     * @param bikeId the UUID of the bike to update
     * @param userId the UUID of the user making the update
     * @param bikeDTO the updated bike details
     * @return the updated BikeDTO
     * @throws NotFoundException if the bike is not found
     */
    public BikeDTO updateBike(UUID bikeId, UUID userId, BikeDTO bikeDTO) {
        Bike bike = bikeRepository.findById(bikeId)
                .orElseThrow(() -> new NotFoundException("Bike with ID " + bikeId + " not found"));

        FieldUpdateUtil.updateFieldIfNotNull(bikeDTO.getBrandName(), bike::setBrandName);
        FieldUpdateUtil.updateFieldIfNotNull(bikeDTO.getModelName(), bike::setModelName);
        FieldUpdateUtil.updateFieldIfNotNull(bikeDTO.getDriveType(), bike::setDriveType);

        if (bikeDTO.getMotorUuid() != null) {
            bike.setMotor(motorRepository.findById(bikeDTO.getMotorUuid()).orElse(null));
        }

        if (bikeDTO.getGearSystemUuid() != null) {
            bike.setGearSystem(gearSystemRepository.findById(bikeDTO.getGearSystemUuid()).orElse(null));
        }

        logger.info("Bike with ID {} updated successfully by user with ID {}", bikeId, userId);
        bikeRepository.save(bike);

        return modelMapper.map(bike, BikeDTO.class);
    }


}
