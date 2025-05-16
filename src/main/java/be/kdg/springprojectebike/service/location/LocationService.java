package be.kdg.springprojectebike.service.location;

import be.kdg.springprojectebike.domain.location.Location;
import be.kdg.springprojectebike.exceptions.NotFoundException;
import be.kdg.springprojectebike.repository.location.LocationRepository;
import be.kdg.springprojectebike.webapi.dto.request.add.AddLocationDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class LocationService {

    private final LocationRepository locationRepository;

    private static final Logger logger = LoggerFactory.getLogger(LocationService.class);

    @Autowired
    public LocationService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    // Fetch all locations
    public List<Location> findAll() {
        return locationRepository.findAll();
    }


    public void deleteLocation(UUID id) {
        Location location = locationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Location with id " + id + " not found"));

        locationRepository.detachTestsFromLocation(id);

        locationRepository.delete(location);
    }

    @Transactional
    public void updateWorkshopName(UUID id, String name) {
        Location location = locationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Location not found"));
        location.setWorkshopName(name);
        locationRepository.save(location);
    }

    public void createLocation(AddLocationDto dto) {
        Location location = new Location();
        location.setWorkshopName(dto.workshopName());
        location.setAddress(dto.address());
        location.setCity(dto.city());
        location.setCountry(dto.Country());
        location.setPostalCode(dto.postalCode());

        locationRepository.save(location);
    }

    public List<Location> findAllLocations(String workshopName) {
        List<Location> locations;

        if (workshopName != null && !workshopName.isEmpty()) {
            locations = locationRepository.findByWorkshopNameContainingIgnoreCase(workshopName);
        } else {
            locations = locationRepository.findAll();
        }

        logger.info("Successfully retrieved all locations with count: {}", locations.size());

        return locations;
    }
}
