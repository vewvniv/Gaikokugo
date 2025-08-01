package com.ledz.gaikokugo.user;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ledz.gaikokugo.user.dto.UserCreateDTO;
import com.ledz.gaikokugo.user.dto.UserResponseDTO;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserCreateDTO userDTO) {
        UserResponseDTO createdUser = userService.createUser(userDTO);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }
}
