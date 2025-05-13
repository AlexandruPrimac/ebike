package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.exceptions.NotFoundException;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.location.LocationService;
import be.kdg.springprojectebike.util.AuthComponent;
import be.kdg.springprojectebike.webapi.dto.request.add.AddLocationDto;
import be.kdg.springprojectebike.webapi.dto.request.put.PutLocationDto;
import be.kdg.springprojectebike.webapi.dto.response.CustomerBikeDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/locations")
@RequiredArgsConstructor
public class LocationApiController {

    private final LocationService locationService;

    //Auth
    private final AuthComponent authComponent;


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remove(@PathVariable UUID id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        if (!authComponent.hasPermissionSuper(userDetails)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        try {
            locationService.deleteLocation(id);
            return ResponseEntity.noContent().build();
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}/name")
    public ResponseEntity<Void> updateWorkshopName(@PathVariable UUID id, @RequestBody PutLocationDto dto, @AuthenticationPrincipal CustomUserDetails userDetails) {
        if (!authComponent.hasPermissionSuper(userDetails)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        try {
            locationService.updateWorkshopName(id, dto.workshopName());
            return ResponseEntity.noContent().build();
        } catch (NotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{id}/create-location")
    public ResponseEntity<Void> createLocation(@RequestBody AddLocationDto dto, @AuthenticationPrincipal CustomUserDetails userDetails) {
        if (!authComponent.hasPermissionSuper(userDetails)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        try {
            locationService.createLocation(dto);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
