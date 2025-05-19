package be.kdg.springprojectebike.service.bike;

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
import be.kdg.springprojectebike.webapi.dto.request.add.AddBikeDto;
import be.kdg.springprojectebike.webapi.dto.request.patch.PatchBikeDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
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

    public BikeService(UserRepository userRepository, BikeRepository bikeRepository, GearSystemRepository gearSystemRepository, MotorRepository motorRepository) {
        this.userRepository = userRepository;
        this.bikeRepository = bikeRepository;
        this.gearSystemRepository = gearSystemRepository;
        this.motorRepository = motorRepository;
    }

    /**
     * Retrieves a Bike Model from the database and converts it to a BikeDTO.
     *
     * @param id the UUID of the bike model
     * @return the found BikeDTO entity
     * @throws NotFoundException if no bike is found with the given ID
     */
    public Bike findBikeById(UUID id) {
        return bikeRepository.findById(id)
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
    public List<Bike> findAll() {
        List<Bike> bikes = bikeRepository.findAllBikesWithGearSystemAndMotor();
        logger.info("Successfully retrieved all Bikes with count: {}", bikes.size());
        return bikes;
    }

    /**
     * Adds a new Bike Model to the database.
     *
     * @param userId the UUID of the user adding the bike
     * @param addBikeDto the BikeDTO containing the new bike details
     * @return the newly created BikeDTO
     * @throws NotFoundException if the user, gear system, or motor is not found
     */
    public Bike addBikeModel(UUID userId, AddBikeDto addBikeDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + userId));

        GearSystem gearSystem = gearSystemRepository.findById(addBikeDto.gearSystemUuid())
                .orElseThrow(() -> new NotFoundException("GearSystem not found with ID: " + addBikeDto.gearSystemUuid()));

        Motor motor = motorRepository.findById(addBikeDto.motorUuid())
                .orElseThrow(() -> new NotFoundException("Motor not found with ID: " + addBikeDto.motorUuid()));

        Bike bike = Bike.builder()
                .brandName(addBikeDto.brandName())
                .modelName(addBikeDto.modelName())
                .driveType(addBikeDto.driveType())
                .motor(motor)
                .gearSystem(gearSystem)
                .createdBy(user)
                .build();

        bike = bikeRepository.save(bike);

        return bike;
    }


    /**
     * Updates an existing Bike Model in the database.
     *
     * @param bikeId the UUID of the bike to update
     * @param userId the UUID of the user making the update
     * @param patchBikeDto the updated bike details
     * @return the updated BikeDTO
     * @throws NotFoundException if the bike is not found
     */
    public Bike updateBike(UUID bikeId, UUID userId, PatchBikeDto patchBikeDto) {
        Bike bike = bikeRepository.findById(bikeId)
                .orElseThrow(() -> new NotFoundException("Bike with ID " + bikeId + " not found"));

        FieldUpdateUtil.updateFieldIfNotNull(patchBikeDto.brandName(), bike::setBrandName);
        FieldUpdateUtil.updateFieldIfNotNull(patchBikeDto.modelName(), bike::setModelName);
        FieldUpdateUtil.updateFieldIfNotNull(patchBikeDto.driveType(), bike::setDriveType);

        UUID motorUuid = patchBikeDto.motorUuid();
        UUID gearSystemUuid = patchBikeDto.gearSystemUuid();

        if (motorUuid != null) {
            bike.setMotor(motorRepository.findById(motorUuid).orElse(null));
        }

        if (gearSystemUuid != null) {
            bike.setGearSystem(gearSystemRepository.findById(gearSystemUuid).orElse(null));
        }

        logger.info("Bike with ID {} updated successfully by user with ID {}", bikeId, userId);
        bikeRepository.save(bike);

        return bike;
    }

    public List<String> findAllUniqueBrands() {
        return bikeRepository.findAll()
                .stream()
                .map(Bike::getBrandName) // Adjust this if your model differs
                .distinct()
                .sorted()
                .toList();
    }

    public List<String> findAllUniqueModels() {
        return bikeRepository.findAll()
                .stream()
                .map(Bike::getModelName)
                .distinct()
                .sorted()
                .toList();
    }

    public List<String> findAllUniqueDriveTypes() {
        return bikeRepository.findAll()
                .stream()
                .map(bike -> bike.getDriveType().name()) // Assuming it's an enum
                .distinct()
                .sorted()
                .toList();
    }

    public Page<Bike> findAllBikes(Pageable pageable) {
        return bikeRepository.findAll(pageable);
    }

    public Page<Bike> findByFilters(String brand, String model, String drive, Pageable pageable) {
        Specification<Bike> spec = Specification.where(null);

        if (brand != null && !brand.isEmpty()) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("brandName"), brand));
        }
        if (model != null && !model.isEmpty()) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("modelName"), model));
        }
        if (drive != null && !drive.isEmpty()) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("driveType"), drive));
        }

        return bikeRepository.findAll(spec, pageable);
    }



}
