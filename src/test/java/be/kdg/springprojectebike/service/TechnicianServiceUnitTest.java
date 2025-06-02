package be.kdg.springprojectebike.service;

import be.kdg.springprojectebike.controller.viewmodel.TechnicianViewModel;
import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.exceptions.NotFoundException;
import be.kdg.springprojectebike.repository.user.TechnicianRepository;
import be.kdg.springprojectebike.service.user.TechnicianService;
import be.kdg.springprojectebike.webapi.dto.request.add.AddTechnicianDto;
import be.kdg.springprojectebike.webapi.dto.request.put.PutTechnicianDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


public class TechnicianServiceUnitTest {

    @Mock
    private TechnicianRepository technicianRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private TechnicianService technicianService;

    private Technician technician;
    private UUID technicianId;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        technicianId = UUID.randomUUID();

        technician = new Technician();
        technician.setUuid(technicianId);
        technician.setUsername("techuser");
        technician.setFirstName("John");
        technician.setLastName("Doe");
        technician.setEmail("john.doe@example.com");
        technician.setPassword("password");
    }

    @Test
    void testFindTechnicianById_Success() {
        when(technicianRepository.findById(technicianId)).thenReturn(Optional.of(technician));
        Technician result = technicianService.findTechnicianById(technicianId);
        assertEquals(technician, result);
    }

    @Test
    void testFindTechnicianById_NotFound() {
        when(technicianRepository.findById(technicianId)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> technicianService.findTechnicianById(technicianId));
    }

    @Test
    void testFindAllTechnicians_NoFilters() {
        when(technicianRepository.findAll()).thenReturn(List.of(technician));
        List<Technician> result = technicianService.findAllTechnicians(null, null);
        assertEquals(1, result.size());
        assertEquals("techuser", result.get(0).getUsername());
    }

    @Test
    void testFindAllTechnicians_WithNameAndEmail() {
        String name = "John";
        String email = "john@example.com";

        when(technicianRepository.findByFirstNameContainingIgnoreCaseAndEmailContainingIgnoreCase(name, email))
                .thenReturn(List.of(technician));

        List<Technician> result = technicianService.findAllTechnicians(name, email);

        assertEquals(1, result.size());
        verify(technicianRepository).findByFirstNameContainingIgnoreCaseAndEmailContainingIgnoreCase(name, email);
    }

    @Test
    void testFindAllTechnicians_WithNameOnly() {
        String name = "John";
        String email = "";

        when(technicianRepository.findByFirstNameContainingIgnoreCase(name))
                .thenReturn(List.of(technician));

        List<Technician> result = technicianService.findAllTechnicians(name, email);

        assertEquals(1, result.size());
        verify(technicianRepository).findByFirstNameContainingIgnoreCase(name);
    }

    @Test
    void testFindAllTechnicians_WithEmailOnly() {
        String name = "";
        String email = "john@example.com";

        when(technicianRepository.findByEmailContainingIgnoreCase(email))
                .thenReturn(List.of(technician));

        List<Technician> result = technicianService.findAllTechnicians(name, email);

        assertEquals(1, result.size());
        verify(technicianRepository).findByEmailContainingIgnoreCase(email);
    }

    @Test
    void testFindAllTechnicians_WithNoNameOrEmail() {
        when(technicianRepository.findAll()).thenReturn(List.of(technician));

        List<Technician> result = technicianService.findAllTechnicians(null, null);

        assertEquals(1, result.size());
        verify(technicianRepository).findAll();
    }

    @Test
    void testFindAllTechnicians_WithEmptyNameAndEmail() {
        when(technicianRepository.findAll()).thenReturn(List.of(technician));

        List<Technician> result = technicianService.findAllTechnicians("", "");

        assertEquals(1, result.size());
        verify(technicianRepository).findAll();
    }

    @Test
    void testCreateTechnician() {
        AddTechnicianDto dto = new AddTechnicianDto("techuser", "John", "Doe", "john.doe@example.com", "plainpass");

        when(passwordEncoder.encode("plainpass")).thenReturn("encodedpass");
        when(technicianRepository.save(any(Technician.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Technician result = technicianService.createTechnician(dto);

        assertEquals("techuser", result.getUsername());
        assertEquals("John", result.getFirstName());
        assertEquals("Doe", result.getLastName());
        assertEquals("john.doe@example.com", result.getEmail());
        assertEquals("encodedpass", result.getPassword());
    }

    @Test
    void testUpdateTechnician_Success() {
        PutTechnicianDto dto = new PutTechnicianDto("newuser", "New", "User", "new@example.com", "newpass");

        when(technicianRepository.findById(technicianId)).thenReturn(Optional.of(technician));
        when(passwordEncoder.encode("newpass")).thenReturn("encodedNewPass");
        when(technicianRepository.save(any(Technician.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Technician updated = technicianService.updateTechnician(technicianId, dto);

        assertEquals("newuser", updated.getUsername());
        assertEquals("new@example.com", updated.getEmail());
        assertEquals("encodedNewPass", updated.getPassword());
    }

    @Test
    void testUpdateTechnician_NotFound() {
        PutTechnicianDto dto = new PutTechnicianDto("u", "f", "l", "e", "p");

        when(technicianRepository.findById(technicianId)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> technicianService.updateTechnician(technicianId, dto));
    }

    @Test
    void testGetAllTechnicians() {
        when(technicianRepository.findAll()).thenReturn(List.of(technician));

        List<TechnicianViewModel> result = technicianService.getAllTechnicians();

        assertEquals(1, result.size());
        assertEquals(technician.getUsername(), result.get(0).username());
    }

    @Test
    void testAddTechnician() {
        when(passwordEncoder.encode("pass")).thenReturn("encodedPass");
        when(technicianRepository.save(any(Technician.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Technician result = technicianService.add("u", "f", "l", "e", "pass");

        assertEquals("u", result.getUsername());
        assertEquals("f", result.getFirstName());
        assertEquals("l", result.getLastName());
        assertEquals("e", result.getEmail());
        assertEquals("encodedPass", result.getPassword());
    }
}
