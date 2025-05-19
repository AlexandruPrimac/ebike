package be.kdg.springprojectebike.config.seeders;

import be.kdg.springprojectebike.domain.bike.Battery;
import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.bike.enums.BikeSize;
import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.repository.bike.CustomerBikeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class CustomerBikeSeeder {

    private final CustomerBikeRepository customerBikeRepository;
    private final BikeSeeder bikeSeeder;
    private final BatterySeeder batterySeeder;
    private final UserSeeder userSeeder;

    @Transactional
    public void seed() {
        List<Bike> bikes = bikeSeeder.getSeededBikes();
        List<Battery> batteries = batterySeeder.getSeededBatteries();
        List<Customer> customers = userSeeder.getSeededCustomers();
        List<CustomerBike> customerBikes = customerBikeRepository.findAll();

        if (bikes.size() < 3 || batteries.size() < 3 || customers.size() < 2 || !customerBikes.isEmpty()) {
            log.warn("Not enough data to seed CustomerBikes.");
            return;
        }

        create("My Bike", "123456", BikeSize.L, 1200.5, batteries.get(1), customers.get(0), bikes.get(0));
        create("Wifes Bike", "123457", BikeSize.M, 450.0, batteries.get(2), customers.get(0), bikes.get(1));
        create("Customer 2 Bike", "123458", BikeSize.S, 0.0, batteries.get(3), customers.get(1), bikes.get(2));
    }

    private void create(String name, String frameNumber, BikeSize size, double odometer,
                        Battery battery, Customer customer, Bike bike) {

        CustomerBike customerBike = CustomerBike.builder()
                .bikeName(name)
                .frameNumber(frameNumber)
                .bikeSize(size)
                .odometerReading(odometer)
                .battery(battery)
                .customer(customer)
                .bike(bike)
                .build();

        customerBikeRepository.save(customerBike);
        log.info("Seeded CustomerBike: '{}' for customer '{} {}'", name,
                customer.getFirstName(), customer.getLastName());
    }
}
