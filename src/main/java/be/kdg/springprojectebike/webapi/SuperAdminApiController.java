package be.kdg.springprojectebike.webapi;

import be.kdg.springprojectebike.webapi.dto.response.UserDto;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.user.SuperAdminService;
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
@RequestMapping("/api/super-admins")
public class SuperAdminApiController {

    private final static Logger logger = LoggerFactory.getLogger(SuperAdminApiController.class);

    //Services
    private final SuperAdminService superAdminService;

    //Mappers
    private final UserDtoMapper userDtoMapper;

    public SuperAdminApiController(SuperAdminService superAdminService, UserDtoMapper userDtoMapper) {
        this.superAdminService = superAdminService;
        this.userDtoMapper = userDtoMapper;
    }

    @GetMapping()
    public ResponseEntity<List<UserDto>> getAllSuperAdmins(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "email", required = false) String email) {

        List<UserDto> users = superAdminService.findAllSuperAdmins(name, email).stream()
                .map(userDtoMapper::toUserDto).toList();
        return ResponseEntity.ok(users);
    }

}
