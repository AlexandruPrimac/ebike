package be.kdg.springprojectebike.service.user;

import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.exceptions.UserNotFoundException;
import be.kdg.springprojectebike.repository.user.CustomerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Customer Service that handles all user information about customers.
 */
@Service
public class CustomerService {

    private static final Logger logger = LoggerFactory.getLogger(CustomerService.class);

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    /**
     * Finds a customer by their unique UUID.
     *
     * @param id The UUID of the customer to find.
     * @return The found Customer object.
     * @throws UserNotFoundException If no customer with the given UUID is found.
     */
    public Customer findCustomerById(UUID id){
        Customer customer = customerRepository.findById(id)
                .orElseThrow(()-> {
                    logger.error("Customer with id {} not found", id);
                    return new UserNotFoundException("Customer with id " + id + " not found");
                });

        logger.info("Customer with id {} found", id);
        return customer;
    }


    /**
     * Retrieves a list of all customers from the database.
     *
     * @return A list of all Customer objects.
     */
    public List<Customer> findAllCustomers(){
        List<Customer> customers = customerRepository.findAll();
        logger.info("Successfully retrieved all Customers with count: {}", customers.size());
        return customers;
    }
}
