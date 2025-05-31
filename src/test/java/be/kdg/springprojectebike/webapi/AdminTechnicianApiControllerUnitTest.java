package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.domain.user.Admin;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.service.user.TechnicianService;
import be.kdg.springprojectebike.service.user.UserService;
import be.kdg.springprojectebike.webapi.dto.request.add.AddTechnicianDto;
import be.kdg.springprojectebike.webapi.dto.response.AdminDto;
import be.kdg.springprojectebike.webapi.dto.response.TechnicianDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.AdminMapper;
import be.kdg.springprojectebike.webapi.dto.response.mapper.TechnicianMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AdminTechnicianApiControllerUnitTest {

    @Mock
    private TechnicianMapper technicianMapper;

    @Mock
    private AdminMapper adminMapper;

    @Mock
    private TechnicianService technicianService;

    @Mock
    private UserService userService;


    @InjectMocks
    private AdminTechnicianApiController controller;

    private Technician technician;
    private Admin admin;
    private TechnicianDto technicianDto;
    private AdminDto adminDto;
    private UUID technicianId;

    @BeforeEach
    void setUp() {
        technicianId = UUID.randomUUID();

        // Create real Technician instance
        technician = new Technician();
        technician.setUuid(technicianId);
        technician.setUsername("tech1");
        technician.setFirstName("John");
        technician.setLastName("Doe");
        technician.setEmail("john.doe@example.com");

        // Create real Admin instance (assuming Admin extends User)
        admin = new Admin();
        admin.setUuid(technicianId);
        admin.setUsername("admin1");
        admin.setFirstName("Admin");
        admin.setLastName("User");
        admin.setEmail("admin@example.com");

        // Create DTOs
        technicianDto = new TechnicianDto(
                technicianId,
                "tech1",
                "John",
                "Doe",
                "john.doe@example.com"
        );

        adminDto = new AdminDto(
                technicianId,
                "admin1",
                "Admin",
                "User",
                "admin@example.com"
        );
    }

    @Test
    void addTechnician_shouldReturnCreatedStatusAndTechnicianDto() {
        // Arrange
        AddTechnicianDto addTechnicianDto = new AddTechnicianDto(
                "tech1", "John", "Doe", "john.doe@example.com", "password123"
        );

        // Mock the service to return our real technician instance
        when(technicianService.add(
                eq("tech1"),
                eq("John"),
                eq("Doe"),
                eq("john.doe@example.com"),
                eq("password123"))
        ).thenReturn(technician);

        when(technicianMapper.toTechnicianDto(technician)).thenReturn(technicianDto);

        // Act
        ResponseEntity<TechnicianDto> response = controller.addTechnician(addTechnicianDto);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(technicianId, response.getBody().uuid());
        assertEquals("tech1", response.getBody().username());

        verify(technicianService).add(
                "tech1", "John", "Doe", "john.doe@example.com", "password123"
        );
        verify(technicianMapper).toTechnicianDto(technician);
    }

    @Test
    void promoteTechnicianToAdmin_shouldReturnOkStatusAndAdminDto() {
        // Arrange
        when(userService.promoteTechnicianToAdmin(technicianId)).thenReturn(admin);
        when(adminMapper.toAdminDto(admin)).thenReturn(adminDto);

        // Act
        ResponseEntity<AdminDto> response = controller.promoteTechnicianToAdmin(technicianId);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(technicianId, response.getBody().uuid());
        assertEquals("admin1", response.getBody().username());

        verify(userService).promoteTechnicianToAdmin(technicianId);
        verify(adminMapper).toAdminDto(admin);
    }

    @Test
    void promoteTechnicianToAdmin_whenTechnicianNotFound_shouldReturnNotFound() {
        // Arrange
        when(userService.promoteTechnicianToAdmin(technicianId)).thenReturn(null);

        // Act
        ResponseEntity<AdminDto> response = controller.promoteTechnicianToAdmin(technicianId);

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());

        verify(userService).promoteTechnicianToAdmin(technicianId);
    }
}

