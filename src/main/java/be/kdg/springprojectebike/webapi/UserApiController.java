package be.kdg.springprojectebike.webapi;


import be.kdg.springprojectebike.webapi.dto.response.UserDto;
import be.kdg.springprojectebike.security.CustomUserDetails;
import be.kdg.springprojectebike.service.user.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserApiController {

    private final UserService userService;

    public UserApiController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping()
    public ResponseEntity<List<UserDto>> getAllUsers(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "email", required = false) String email) {

        List<UserDto> users = userService.findAllUsersForDashboard(name, email, userDetails);
        return ResponseEntity.ok(users);
    }
}
