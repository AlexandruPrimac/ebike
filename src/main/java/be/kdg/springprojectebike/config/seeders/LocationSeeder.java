package be.kdg.springprojectebike.config.seeders;

import be.kdg.springprojectebike.domain.location.Location;
import be.kdg.springprojectebike.repository.location.LocationRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class LocationSeeder {
    private final LocationRepository locationRepository;

    @PostConstruct
    public void seed() {
        create("Antwerp Bike Repair", "Lange Kievitstraat 50", "Antwerp", "Belgium", "2018");
        create("Mechelen E-Bike", "Hanswijkstraat 5", "Mechelen", "Belgium", "2800");
        create("Ghent Cycle Hub", "Veldstraat 78", "Ghent", "Belgium", "9000");
        create("Brussels Urban Bikes", "Rue du Midi 146", "Brussels", "Belgium", "1000");
    }

    private void create(String name, String address, String city, String country, String postal) {
        if (locationRepository.findAll().stream().noneMatch(loc -> loc.getWorkshopName().equalsIgnoreCase(name))) {
            Location loc = new Location();
            loc.setWorkshopName(name);
            loc.setAddress(address);
            loc.setCity(city);
            loc.setCountry(country);
            loc.setPostalCode(postal);
            locationRepository.save(loc);
            log.info("Seeded Location: {}", name);
        }
    }
}