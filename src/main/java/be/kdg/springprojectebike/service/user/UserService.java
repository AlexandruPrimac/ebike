package be.kdg.springprojectebike.service.user;

import be.kdg.springprojectebike.domain.user.User;
import be.kdg.springprojectebike.repository.user.UserRepository;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

/**
 * Add Note
 */
@Service
public class UserService {

    private static final Logger logger = Logger.getLogger(UserService.class.getName());

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

}
