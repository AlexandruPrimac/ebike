package be.kdg.springprojectebike.service.bike;

import be.kdg.springprojectebike.webapi.dto.GearSystemDTO;
import be.kdg.springprojectebike.domain.bike.GearSystem;
import be.kdg.springprojectebike.repository.bike.GearSystemRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GearSystemService {

    private final static Logger logger = LoggerFactory.getLogger(GearSystemService.class);

    private final GearSystemRepository gearSystemRepository;
    private final ModelMapper modelMapper;

    public GearSystemService(GearSystemRepository gearSystemRepository, ModelMapper modelMapper) {
        this.gearSystemRepository = gearSystemRepository;
        this.modelMapper = modelMapper;
    }

    /**
     * Retrieves a list of all Gears from the database.
     *
     * @return A list of all GearSystem objects.
     */
    public List<GearSystemDTO> findAll() {
        List<GearSystem> gearSystems = gearSystemRepository.findAll();

        logger.info("Successfully retrieved all Gear Systems with count: {}", gearSystems.size());

        return gearSystems.stream()
                .map(gearSystem -> modelMapper.map(gearSystem, GearSystemDTO.class))
                .toList();
    }

}
