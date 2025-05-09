package be.kdg.springprojectebike.service.location;

import be.kdg.springprojectebike.domain.location.Location;
import be.kdg.springprojectebike.repository.location.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocationService {

    private final LocationRepository locationRepository;

    @Autowired
    public LocationService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    // Fetch all locations
    public List<Location> findAll() {
        return locationRepository.findAll();
    }
}
