package be.kdg.springprojectebike.service.bike;

import be.kdg.springprojectebike.api.dto.BikeDTO;
import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.repository.bike.BikeRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BikeService {

    private final static Logger logger = LoggerFactory.getLogger(BikeService.class);

    private final BikeRepository bikeRepository;
    private final ModelMapper modelMapper;

    public BikeService(BikeRepository bikeRepository, ModelMapper modelMapper) {
        this.bikeRepository = bikeRepository;
        this.modelMapper = modelMapper;
    }

    /**
     * Retrieves a list of all Bike (Models) from the database.
     *
     * @return A list of all Bikes objects.
     */
    public List<BikeDTO> findAll() {
        List<Bike> bikes = bikeRepository.findAll();

        logger.info("Successfully retrieved all Bikes with count: {}", bikes.size());

        return bikes.stream()
                .map(bike -> modelMapper.map(bike, BikeDTO.class))
                .toList();
    }

}
