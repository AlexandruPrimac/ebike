package be.kdg.springprojectebike.service.user;

import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.domain.user.User;
import be.kdg.springprojectebike.exceptions.NotFoundException;
import be.kdg.springprojectebike.repository.user.CustomerRepository;
import be.kdg.springprojectebike.repository.user.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Customer Service that handles all user information about customers.
 */
@Service
public class CustomerService {

    private static final Logger logger = LoggerFactory.getLogger(CustomerService.class);

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public CustomerService(CustomerRepository customerRepository, PasswordEncoder passwordEncoder, UserRepository userRepository) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    /**
     * Finds a customer by their unique UUID.
     *
     * @param id The UUID of the customer to find.
     * @return The found Customer object.
     * @throws NotFoundException If no customer with the given UUID is found.
     */
    public Customer findCustomerById(UUID id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Customer with id {} not found", id);
                    return new NotFoundException("Customer with id " + id + " not found");
                });

        logger.info("Customer with id {} found", id);
        return customer;
    }

    /**
     * Retrieves a list of all customers from the database.
     *
     * @return A list of all Customer objects.
     */
    public List<Customer> findAllCustomers(String name, String email) {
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

        return customers;
    }

    /**
     * Updates an existing customer with the provided customer details.
     *
     * @param id the unique identifier of the customer to be updated
     * @return the updated customer DTO after saving it to the repository
     */
    public Customer updateCustomer(UUID id, String username, String firstName, String lastName, String email, String password) {
        Customer customer = findCustomerById(id);

        if (username != null) {
            customer.setUsername(username);
        }

        if (firstName != null) {
            customer.setFirstName(firstName);
        }

        if (lastName != null) {
            customer.setLastName(lastName);
        }

        if (email != null) {
            customer.setEmail(email);
        }

        if (password != null) {
            // Assuming you want to hash the password before saving
            customer.setPassword(passwordEncoder.encode(password));
        }

        // Log the update
        logger.info("Successfully updated Customer with id: {}", id);

        // Save the updated customer
        return customerRepository.save(customer);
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

    public User getUserById(UUID id) {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            logger.info("Found user with ID: {}", id);
            return user.get();
        } else {
            throw new org.webjars.NotFoundException("User not found with ID: " + id);
        }
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}
