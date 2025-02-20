package be.kdg.springprojectebike.service.user;

import be.kdg.springprojectebike.repository.user.UserRepository;
import org.springframework.stereotype.Service;

/**
 * Add Note
 */
@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


}
