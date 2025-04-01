package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.webapi.dto.response.UserDto;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.user.AdminService;
import be.kdg.springprojectebike.webapi.dto.response.mapper.UserDtoMapper;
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

    //Services
    private final AdminService adminService;

    //Mappers
    private final UserDtoMapper userDtoMapper;

    public AdminApiController(AdminService adminService, UserDtoMapper userDtoMapper) {
        this.adminService = adminService;
        this.userDtoMapper = userDtoMapper;
    }

    @GetMapping()
    public ResponseEntity<List<UserDto>> getAllAdmins(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "email", required = false) String email) {

        List<UserDto> users = adminService.findAllAdmins(name, email).stream()
                .map(userDtoMapper::toUserDto).toList();
        return ResponseEntity.ok(users);
    }

}
