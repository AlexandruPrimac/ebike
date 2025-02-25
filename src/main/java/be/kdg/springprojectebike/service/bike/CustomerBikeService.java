package be.kdg.springprojectebike.service.bike;

import be.kdg.springprojectebike.api.dto.CustomerBikeDTO;
import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.repository.bike.CustomerBikeRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CustomerBikeService {

    private final static Logger logger = LoggerFactory.getLogger(CustomerBikeService.class);

    private final CustomerBikeRepository customerBikeRepository;
    private final ModelMapper modelMapper;

    public CustomerBikeService(CustomerBikeRepository customerBikeRepository, ModelMapper modelMapper) {
        this.customerBikeRepository = customerBikeRepository;
        this.modelMapper = modelMapper;
    }

    public List<CustomerBikeDTO> getBikesByCustomerId(UUID id) {
        List<CustomerBike> customerBikes = customerBikeRepository.findByCustomerUuid(id);

        return customerBikes.stream()
                .map(customerBike -> modelMapper.map(customerBike, CustomerBikeDTO.class)).collect(Collectors.toList());
    }
}
