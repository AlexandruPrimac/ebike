package be.kdg.springprojectebike.service.technician;

import be.kdg.springprojectebike.domain.user.Technician;
import be.kdg.springprojectebike.exceptions.NotFoundException;
import be.kdg.springprojectebike.repository.user.TechnicianRepository;
import be.kdg.springprojectebike.service.user.TechnicianService;
import be.kdg.springprojectebike.webapi.dto.request.put.PutTechnicianDto;
import be.kdg.springprojectebike.webapi.dto.response.mapper.TechnicianMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TechnicianServiceTest {

    @Mock
    private TechnicianRepository technicianRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private TechnicianService technicianService;

    @Mock
    private TechnicianMapper technicianMapper;

    @Test
    void updateTechnician_Success() {
        UUID id = UUID.randomUUID();
        Technician existingTechnician = new Technician();
        existingTechnician.setUsername("OldName");
        existingTechnician.setEmail("old@example.com");
        existingTechnician.setPassword("oldPassword");

        PutTechnicianDto putTechnicianDto = new PutTechnicianDto(
                "newName",
                "",
                "",
                "new@example.com",
                ""
                );

        when(technicianRepository.findById(id)).thenReturn(Optional.of(existingTechnician));
        when(technicianRepository.save(any(Technician.class))).thenReturn(existingTechnician);

        Technician updatedTechnician = technicianService.updateTechnician(id, putTechnicianDto);

        assertEquals("newName", updatedTechnician.getUsername());
        assertEquals("new@example.com", updatedTechnician.getEmail());
        verify(technicianRepository, times(1)).save(existingTechnician);
    }

    @Test
    void updateTechnician_NotFound() {
        UUID id = UUID.randomUUID();
        PutTechnicianDto putTechnicianDto = new PutTechnicianDto(
                "NewName",
                "",
                "",
                "",
                ""
        );

        when(technicianRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> technicianService.updateTechnician(id, putTechnicianDto));
    }
}

