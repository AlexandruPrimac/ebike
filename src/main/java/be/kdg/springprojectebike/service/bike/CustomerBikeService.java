package be.kdg.springprojectebike.service.bike;

import be.kdg.springprojectebike.api.dto.CreateCustomerBikeDTO;
import be.kdg.springprojectebike.api.dto.CustomerBikeDTO;
import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.bike.enums.BikeSize;
import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.exceptions.UserNotFoundException;
import be.kdg.springprojectebike.repository.bike.BikeRepository;
import be.kdg.springprojectebike.repository.bike.CustomerBikeRepository;
import be.kdg.springprojectebike.repository.user.CustomerRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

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

    public List<CustomerBikeDTO> getBikesByCustomerId(UUID id) {
        List<CustomerBike> customerBikes = customerBikeRepository.findByCustomerUuid(id);

        return customerBikes.stream()
                .map(customerBike -> modelMapper.map(customerBike, CustomerBikeDTO.class)).collect(Collectors.toList());
    }

    public CustomerBikeDTO addBikeToCustomer(UUID id, CreateCustomerBikeDTO bikeDTO) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(()-> {
                    logger.error("Customer with id {} not found", id);
                    return new UserNotFoundException("Customer with id " + id + " not found");
                });

        Bike bike = bikeRepository.findById(bikeDTO.getBikeId())
                .orElseThrow(()-> {
                    logger.error("Bike with id {} not found", bikeDTO.getBikeId());
                    return new UserNotFoundException("Bike with id " + id + " not found");
                });

        CustomerBike customerBike = CustomerBike.builder()
                .customer(customer)
                .bikeName(bikeDTO.getBikeName())
                .frameNumber(bikeDTO.getFrameNumber())
                .bikeSize(BikeSize.valueOf(bikeDTO.getBikeSize()))
                .odometerReading(bikeDTO.getOdometerReading())
                .bike(bike)
                .build();

        CustomerBike savedBike = customerBikeRepository.save(customerBike);
        return modelMapper.map(savedBike, CustomerBikeDTO.class);
    }
}
