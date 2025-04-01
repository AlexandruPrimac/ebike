package be.kdg.springprojectebike.webapi;


import be.kdg.springprojectebike.webapi.dto.*;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.exceptions.NotFoundException;
import be.kdg.springprojectebike.service.bike.CustomerBikeService;
import be.kdg.springprojectebike.service.user.CustomerService;
import be.kdg.springprojectebike.util.AuthComponent;
import be.kdg.springprojectebike.webapi.dto.request.AddCustomerDto;
import be.kdg.springprojectebike.webapi.dto.request.PatchCustomerDto;
import be.kdg.springprojectebike.webapi.dto.response.CustomerDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.CustomerMapper;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/customers")
public class CustomerApiController {

    private static final Logger logger = LoggerFactory.getLogger(CustomerApiController.class);

    private final CustomerService customerService;
    private final CustomerBikeService customerBikeService;
    private final AuthComponent authComponent;
    private final CustomerMapper customerMapper;

    public CustomerApiController(CustomerService customerService, CustomerBikeService customerBikeService, AuthComponent authComponent, CustomerMapper customerMapper) {
        this.customerService = customerService;
        this.customerBikeService = customerBikeService;
        this.authComponent = authComponent;
        this.customerMapper = customerMapper;
    }

    @GetMapping()
    public ResponseEntity<List<UserDTO>> getAllCustomers(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "email", required = false) String email) {


        List<UserDTO> users = customerService.findAllCustomers(name, email);
        return ResponseEntity.ok(users);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('SUPER_ADMIN')")
    public ResponseEntity<CustomerDto> updateCustomer(@PathVariable UUID id, @RequestBody PatchCustomerDto patchCustomerDto, @AuthenticationPrincipal CustomUserDetails userDetails) {

        if (!authComponent.hasPermission(userDetails, id)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        CustomerDto customerDto = customerMapper.toCustomerDto(customerService.updateCustomer(id, patchCustomerDto));

        return ResponseEntity.ok(customerDto);
    }

    @GetMapping("/{id}/bikes")
    public ResponseEntity<List<CustomerBikeDTO>> getBikesByCustomerId(
            @PathVariable UUID id,
            @RequestParam(required = false, defaultValue = "") String q,
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        if (!authComponent.hasPermissionWithTechnician(userDetails, id)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        // Fetch all bikes for the customer
        List<CustomerBikeDTO> customerBikes = customerBikeService.getBikesByCustomerId(id);

        // Filter bikes based on the search query (case-insensitive)
        if (!q.isEmpty()) {
            customerBikes = customerBikes.stream()
                    .filter(bike -> bike.getBikeName().toLowerCase().contains(q.toLowerCase()))
                    .collect(Collectors.toList());
        }

        return ResponseEntity.ok(customerBikes);
    }


    @PostMapping("/{id}/bikes")
    public ResponseEntity<CustomerBikeDTO> addBikeToCustomer(@PathVariable UUID id, @RequestBody CreateCustomerBikeDTO bikeDTO, @AuthenticationPrincipal CustomUserDetails userDetails) {
        if (!authComponent.hasPermissionWithTechnician(userDetails, id)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        CustomerBikeDTO savedBike = customerBikeService.addBikeToCustomer(id, bikeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBike);
    }

    @PutMapping("/{id}/bikes/{bikeId}")
    public ResponseEntity<CustomerBikeDTO> updateBikeForCustomer(@PathVariable UUID id, @PathVariable UUID bikeId, @RequestBody CustomerBikeDTO bikeDTO, @AuthenticationPrincipal CustomUserDetails userDetails) {
        if (!authComponent.hasPermissionWithTechnician(userDetails, id)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        CustomerBikeDTO updatedBike = customerBikeService.updateCustomerBike(id, bikeId, bikeDTO);
        return ResponseEntity.status(HttpStatus.OK).body(updatedBike);
    }

    @DeleteMapping("/{id}/bikes/{bikeId}")
    public ResponseEntity<Void> removeBikeFromCustomer(@PathVariable UUID id, @PathVariable UUID bikeId, @AuthenticationPrincipal CustomUserDetails userDetails) {

        if (!authComponent.hasPermissionWithTechnician(userDetails, id)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        try {
            customerBikeService.removeCustomerBike(id, bikeId);
            return ResponseEntity.noContent().build();
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<CustomerDto> addUser(@Valid @RequestBody final AddCustomerDto userDto) {
        final Customer user = customerService.add(userDto.username(), userDto.firstName(), userDto.lastName(), userDto.email(), userDto.password());
        return ResponseEntity.status(HttpStatus.CREATED).body(customerMapper.toCustomerDto(user));
    }

}
