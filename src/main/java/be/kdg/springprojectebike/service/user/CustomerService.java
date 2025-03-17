package be.kdg.springprojectebike.service.user;

import be.kdg.springprojectebike.api.dto.CustomerDTO;
import be.kdg.springprojectebike.api.dto.UserDTO;
import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.exceptions.UserNotFoundException;
import be.kdg.springprojectebike.repository.user.CustomerRepository;
import be.kdg.springprojectebike.util.FieldUpdateUtil;
import be.kdg.springprojectebike.viewmodel.user.CustomerViewModel;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Customer Service that handles all user information about customers.
 */
@Service
public class CustomerService {

    private static final Logger logger = LoggerFactory.getLogger(CustomerService.class);

    private final ModelMapper modelMapper;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerService(ModelMapper modelMapper, CustomerRepository customerRepository, PasswordEncoder passwordEncoder) {
        this.modelMapper = modelMapper;
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Finds a customer by their unique UUID.
     *
     * @param id The UUID of the customer to find.
     * @return The found Customer object.
     * @throws UserNotFoundException If no customer with the given UUID is found.
     */
    public Customer findCustomerById(UUID id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Customer with id {} not found", id);
                    return new UserNotFoundException("Customer with id " + id + " not found");
                });

        logger.info("Customer with id {} found", id);
        return customer;
    }

    /**
     * Finds a customer by UUID and converts it to a CustomerViewModel.
     *
     * @param id The UUID of the customer.
     * @return The CustomerViewModel.
     * @throws UserNotFoundException If no customer with the given UUID is found.
     */
    public CustomerViewModel findCustomerViewModelById(UUID id) {
        Customer customer = findCustomerById(id);
        return modelMapper.map(customer, CustomerViewModel.class);
    }

    /**
     * Retrieves a list of all customers from the database.
     *
     * @return A list of all Customer objects.
     */
    public List<UserDTO> findAllCustomers(String name, String email) {
        List<Customer> customers;

        if (name != null && !name.isEmpty() && email != null && !email.isEmpty()) {
            customers = customerRepository.findByFirstNameContainingIgnoreCaseAndEmailContainingIgnoreCase(name, email);
        } else if (name != null && !name.isEmpty()) {
            customers = customerRepository.findByFirstNameContainingIgnoreCase(name);
        } else if (email != null && !email.isEmpty()) {
            customers = customerRepository.findByEmailContainingIgnoreCase(email);
        } else {
            customers = customerRepository.findAll();
        }

        logger.info("Successfully retrieved all Customers with count: {}", customers.size());

        return customers.stream()
                .map(customer -> modelMapper.map(customer, UserDTO.class))
                .toList();
    }

    /**
     * Updates an existing customer with the provided customer details.
     *
     * @param id          the unique identifier of the customer to be updated
     * @param customerDTO the data transfer object containing the customer details to update
     * @return the updated customer DTO after saving it to the repository
     */
    public CustomerDTO updateCustomer(UUID id, CustomerDTO customerDTO) {
        Customer customer = findCustomerById(id);

        FieldUpdateUtil.updateFieldIfNotNull(customerDTO.getUsername(), customer::setUsername);
        FieldUpdateUtil.updateFieldIfNotNull(customerDTO.getFirstName(), customer::setFirstName);
        FieldUpdateUtil.updateFieldIfNotNull(customerDTO.getLastName(), customer::setLastName);
        FieldUpdateUtil.updateFieldIfNotNull(customerDTO.getEmail(), customer::setEmail);
        FieldUpdateUtil.updateFieldIfNotNull(customerDTO.getPassword(), customer::setPassword);

        logger.info("Successfully updated Customer with id: {} ", id);
        customerRepository.save(customer);

        return modelMapper.map(customer, CustomerDTO.class);
    }

    public Customer add(String username, String firstName, String lastName, String email, String password) {
        Customer user = new Customer();
        logger.info("Adding user: {}", user);
        user.setUsername(username);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        return customerRepository.save(user);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}
