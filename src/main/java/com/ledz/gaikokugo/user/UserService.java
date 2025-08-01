package com.ledz.gaikokugo.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ledz.gaikokugo.user.dto.UserCreateDTO;
import com.ledz.gaikokugo.user.dto.UserResponseDTO;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDTO createUser(UserCreateDTO userData) {
        String hashedPassword = passwordEncoder.encode(userData.password());

        User newUser = new User();
        newUser.setEmail(userData.email());
        newUser.setUsername(userData.username());
        newUser.setFirstName(userData.firstName());
        newUser.setLastName(userData.lastName());
        newUser.setPasswordHash(hashedPassword);

        User savedUser = userRepository.save(newUser);

        return toUserResponseDTO(savedUser);
    }

    private UserResponseDTO toUserResponseDTO(User user) {
        return new UserResponseDTO(
            user.getId(),
            user.getEmail(),
            user.getUsername(),
            user.getFirstName(),
            user.getLastName(),
            user.getIsEmailVerified(),
            user.getCreatedAt()
        );
    }
}
