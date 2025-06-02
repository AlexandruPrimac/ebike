package be.kdg.springprojectebike.service.bike;

import be.kdg.springprojectebike.domain.bike.Battery;
import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.exceptions.NotFoundException;
import be.kdg.springprojectebike.repository.bike.BikeRepository;
import be.kdg.springprojectebike.repository.bike.CustomerBikeRepository;
import be.kdg.springprojectebike.repository.user.CustomerRepository;
import be.kdg.springprojectebike.util.FieldUpdateUtil;
import be.kdg.springprojectebike.webapi.dto.request.add.AddCustomerBikeDto;
import be.kdg.springprojectebike.webapi.dto.request.put.PutCustomerBikeDto;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CustomerBikeService {

    private final static Logger logger = LoggerFactory.getLogger(CustomerBikeService.class);

    private final ModelMapper modelMapper;
    private final CustomerRepository customerRepository;
    private final CustomerBikeRepository customerBikeRepository;
    private final BikeRepository bikeRepository;

    public CustomerBikeService(ModelMapper modelMapper, CustomerRepository customerRepository, CustomerBikeRepository customerBikeRepository, BikeRepository bikeRepository) {
        this.modelMapper = modelMapper;
        this.customerRepository = customerRepository;
        this.customerBikeRepository = customerBikeRepository;
        this.bikeRepository = bikeRepository;
    }

    /**
     * Finds a CustomerBike by its ID.
     *
     * @param id the UUID of the customer bike
     * @return the found CustomerBike entity
     * @throws NotFoundException if no bike is found with the given ID
     */
    public CustomerBike findById(UUID id) {
        return customerBikeRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Customer Bike with id {} not found", id);
                    return new NotFoundException("Customer Bike with id " + id + " not found");
                });
    }

    /**
     * Retrieves all bikes associated with a specific customer.
     *
     * @param id the UUID of the customer
     * @return a list of CustomerBikeDTOs
     */
    public List<CustomerBike> getBikesByCustomerId(UUID id) {
        List<CustomerBike> customerBikes = customerBikeRepository.findByCustomerUuid(id);
        logger.info("Successfully retrieved all Customer {} Bikes with count: {}", id, customerBikes.size());

        return customerBikes;
    }

    /**
     * Adds a new bike to a customer.
     *
     * @param id      the UUID of the customer
     * @param addCustomerBikeDto the bike details to be added
     * @return the created CustomerBikeDTO
     * @throws NotFoundException if the customer or bike is not found
     */
    public CustomerBike addBikeToCustomer(UUID id, AddCustomerBikeDto addCustomerBikeDto) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Customer with id {} not found", id);
                    return new NotFoundException("Customer with id " + id + " not found");
                });

        Bike bike = bikeRepository.findById(addCustomerBikeDto.bikeId())
                .orElseThrow(() -> {
                    logger.error("Bike with id {} not found", addCustomerBikeDto.bikeId());
                    return new NotFoundException("Bike with id " + addCustomerBikeDto.bikeId() + " not found");
                });

        Battery battery = new Battery();
        battery.setMaxCapacity(500.0);

        CustomerBike customerBike = CustomerBike.builder()
                .customer(customer)
                .bikeName(addCustomerBikeDto.bikeName())
                .frameNumber(addCustomerBikeDto.frameNumber())
                .bikeSize(addCustomerBikeDto.bikeSize())
                .battery(battery)
                .bike(bike)
                .build();

        customerBikeRepository.save(customerBike);

        return customerBike;
    }

    /**
     * Updates an existing customer bike.
     *
     * @param id      the UUID of the customer
     * @param bikeId  the UUID of the customer bike
     * @param putCustomerBikeDto the updated bike details
     * @return the updated CustomerBikeDTO
     * @throws NotFoundException if the bike is not found
     */
    public CustomerBike updateCustomerBike(UUID id, UUID bikeId, PutCustomerBikeDto putCustomerBikeDto) {
        CustomerBike customerBike = findById(bikeId);

        FieldUpdateUtil.updateFieldIfNotNull(putCustomerBikeDto.bikeName(), customerBike::setBikeName);
        FieldUpdateUtil.updateFieldIfNotNull(putCustomerBikeDto.frameNumber(), customerBike::setFrameNumber);
        FieldUpdateUtil.updateFieldIfNotNull(putCustomerBikeDto.bikeSize(), customerBike::setBikeSize);

        logger.info("Customer Bike with id {} updated successfully for customer with id {}", bikeId,  id);
        customerBikeRepository.save(customerBike);

        return customerBike;
    }

    /**
     * Removes a customer bike.
     *
     * @param id      the UUID of the customer
     * @param bikeId  the UUID of the customer bike
     * @throws NotFoundException if the bike is not found
     */
    public void removeCustomerBike(UUID id, UUID bikeId) {
        CustomerBike customerBike = findById(bikeId);

        if (customerBike == null) {
            throw new NotFoundException("Bike with ID " + bikeId + " not found.");
        }

        customerBikeRepository.delete(customerBike);

        logger.info("Customer Bike with id {} removed successfully for customer with id {}", bikeId, id);
    }

}
