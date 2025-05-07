package be.kdg.springprojectebike.webapi;


import be.kdg.springprojectebike.domain.user.Customer;
import be.kdg.springprojectebike.exceptions.NotFoundException;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.bike.CustomerBikeService;
import be.kdg.springprojectebike.service.user.CustomerService;
import be.kdg.springprojectebike.util.AuthComponent;
import be.kdg.springprojectebike.webapi.dto.request.add.AddCustomerBikeDto;
import be.kdg.springprojectebike.webapi.dto.request.add.AddCustomerDto;
import be.kdg.springprojectebike.webapi.dto.request.patch.PatchCustomerDto;
import be.kdg.springprojectebike.webapi.dto.request.put.PutCustomerBikeDto;
import be.kdg.springprojectebike.webapi.dto.response.CustomerBikeDto;
import be.kdg.springprojectebike.webapi.dto.response.CustomerDto;
import be.kdg.springprojectebike.webapi.dto.response.UserDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.CustomerBikeMapper;
import be.kdg.springprojectebike.webapi.dto.response.mapper.CustomerMapper;
import be.kdg.springprojectebike.webapi.dto.response.mapper.UserMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerApiController {

    private static final Logger logger = LoggerFactory.getLogger(CustomerApiController.class);

    //Services
    private final CustomerService customerService;
    private final CustomerBikeService customerBikeService;

    //Auth
    private final AuthComponent authComponent;

    //Mappers
    private final CustomerMapper customerMapper;
    private final CustomerBikeMapper customerBikeMapper;
    private final UserMapper userMapper;

    @GetMapping()
    public ResponseEntity<List<UserDto>> getAllCustomers(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "email", required = false) String email) {


        List<UserDto> users = customerService.findAllCustomers(name, email).stream()
                .map(userMapper::toUserDto).toList();
        return ResponseEntity.ok(users);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CustomerDto> updateCustomer(@PathVariable UUID id, @RequestBody PatchCustomerDto patchCustomerDto, @AuthenticationPrincipal CustomUserDetails userDetails) {

        try {
            logger.info("Received update request for customer {}: {}", id, patchCustomerDto);

            Customer updatedCustomer = customerService.updateCustomer(
                    id,
                    patchCustomerDto.username(),
                    patchCustomerDto.firstName(),
                    patchCustomerDto.lastName(),
                    patchCustomerDto.email(),
                    patchCustomerDto.password());

            return ResponseEntity.ok(customerMapper.toCustomerDto(updatedCustomer));

        } catch (EntityNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            logger.error("Error updating customer: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new CustomerDto(id, e.getMessage(), null, null, null));
        }
    }

    @GetMapping("/{id}/bikes")
    public ResponseEntity<List<CustomerBikeDto>> getBikesByCustomerId(
            @PathVariable UUID id,
            @RequestParam(required = false, defaultValue = "") String q,
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        if (!authComponent.hasPermissionWithTechnician(userDetails, id)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        List<CustomerBikeDto> customerBikes = customerBikeService.getBikesByCustomerId(id).stream()
                .map(customerBikeMapper::toCustomerBikeDto).toList();

        // Filter bikes based on the search query (case-insensitive)
        if (!q.isEmpty()) {
            customerBikes = customerBikes.stream()
                    .filter(bike -> bike.bikeName().toLowerCase().contains(q.toLowerCase()))
                    .collect(Collectors.toList());
        }

        return ResponseEntity.ok(customerBikes);
    }


    @PostMapping("/{id}/bikes")
    public ResponseEntity<CustomerBikeDto> addBikeToCustomer(@PathVariable UUID id, @RequestBody AddCustomerBikeDto addCustomerBikeDto, @AuthenticationPrincipal CustomUserDetails userDetails) {
        if (!authComponent.hasPermissionWithTechnician(userDetails, id)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        CustomerBikeDto savedBike = customerBikeMapper.toCustomerBikeDto(customerBikeService.addBikeToCustomer(id, addCustomerBikeDto));
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBike);
    }

    @PutMapping("/{id}/bikes/{bikeId}")
    public ResponseEntity<CustomerBikeDto> updateBikeForCustomer(@PathVariable UUID id, @PathVariable UUID bikeId, @RequestBody PutCustomerBikeDto putCustomerBikeDto, @AuthenticationPrincipal CustomUserDetails userDetails) {
        if (!authComponent.hasPermissionWithTechnician(userDetails, id)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        CustomerBikeDto updatedBike = customerBikeMapper.toCustomerBikeDto(customerBikeService.updateCustomerBike(id, bikeId, putCustomerBikeDto));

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
    public ResponseEntity<CustomerDto> addUser(@Valid @RequestBody final AddCustomerDto addCustomerDto) {
        final Customer user = customerService.add(addCustomerDto.username(), addCustomerDto.firstName(), addCustomerDto.lastName(), addCustomerDto.email(), addCustomerDto.password());
        return ResponseEntity.status(HttpStatus.CREATED).body(customerMapper.toCustomerDto(user));
    }

}
