package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.webapi.dto.UserDTO;
import be.kdg.springprojectebike.domain.user.CustomUserDetails;
import be.kdg.springprojectebike.service.user.AdminService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
public class AdminApiController {

    private final static Logger logger = LoggerFactory.getLogger(AdminApiController.class);

    private final AdminService adminService;

    public AdminApiController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping()
    public ResponseEntity<List<UserDTO>> getAllAdmins(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "email", required = false) String email) {

        List<UserDTO> users = adminService.findAllAdmins(name, email);
        return ResponseEntity.ok(users);
    }

}
