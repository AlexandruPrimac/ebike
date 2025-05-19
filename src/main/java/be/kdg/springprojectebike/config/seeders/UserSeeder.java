package be.kdg.springprojectebike.config.seeders;

import be.kdg.springprojectebike.domain.user.*;
import be.kdg.springprojectebike.repository.user.UserRepository;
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
public class UserSeeder {

    private final UserRepository userRepository;

    @Transactional
    public void seed() {
        createCustomer("bob", "sponge", "customer", "customer@example.com", "$2a$10$7KoHadmIhA78QNenXHtEeuOiLJLYbe35XdUU8dKBVaPgM9CfxnSEm");
        createCustomer("tanguy", "geraedts", "tanguy", "tanguy.geraedts@student.kdg.be","$2a$12$7uKJwjQze3WEdiAHIhab5.0iluqZM77ika2TfBl2xyBAg8/coDS0y");

        createTechnician("star", "patrik", "technician", "technician@example.com", "$2a$10$rPfEM6LqOBakAcCjjbeiS.3meHjOTxsEyADgZ1.kepxEMQK7VRyPm");
        createAdmin("george", "lucas", "admin", "admin@example.com", "$2a$10$8N4IGRLlQxPoWz6fOB1Tn./nWLbodrZVcHoMZTMi9Xn2USlbENc3e");
        createSuperAdmin("man", "super", "superadmin", "superadmin@example.com", "$2a$10$PRilLH54M5rqaYPRjCAJEuV6U35TO/Lo4mAjBbdoFAluOTNm4LSoG");
    }

    private void createCustomer(String firstName, String lastName, String username, String email, String password) {
        if (userRepository.findByEmail(email).isPresent()) return;

        Customer customer = new Customer();
        customer.setFirstName(firstName);
        customer.setLastName(lastName);
        customer.setUsername(username);
        customer.setEmail(email);
        customer.setPassword(password);
        userRepository.save(customer);
        log.info("Seeded customer: {}", email);
    }

    private void createTechnician(String firstName, String lastName, String username, String email, String password) {
        if (userRepository.findByEmail(email).isPresent()) return;

        Technician tech = new Technician();
        tech.setFirstName(firstName);
        tech.setLastName(lastName);
        tech.setUsername(username);
        tech.setEmail(email);
        tech.setPassword(password);
        userRepository.save(tech);
        log.info("Seeded technician: {}", email);
    }

    private void createAdmin(String firstName, String lastName, String username, String email, String password) {
        if (userRepository.findByEmail(email).isPresent()) return;

        Admin admin = new Admin();
        admin.setFirstName(firstName);
        admin.setLastName(lastName);
        admin.setUsername(username);
        admin.setEmail(email);
        admin.setPassword(password);
        userRepository.save(admin);
        log.info("Seeded admin: {}", email);
    }

    private void createSuperAdmin(String firstName, String lastName, String username, String email, String password) {
        if (userRepository.findByEmail(email).isPresent()) return;

        SuperAdmin superAdmin = new SuperAdmin();
        superAdmin.setFirstName(firstName);
        superAdmin.setLastName(lastName);
        superAdmin.setUsername(username);
        superAdmin.setEmail(email);
        superAdmin.setPassword(password);
        userRepository.save(superAdmin);
        log.info("Seeded superadmin: {}", email);
    }

    public List<Customer> getSeededCustomers() {
        return userRepository.findAll()
                .stream()
                .filter(user -> user instanceof Customer)
                .map(user -> (Customer) user)
                .toList();
    }
}
