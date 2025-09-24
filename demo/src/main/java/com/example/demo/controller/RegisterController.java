package com.example.demo.controller;

import com.example.demo.DTO.User.UserRequestDTO;
import com.example.demo.DTO.User.UserResponseDTO;
import com.example.demo.Mapping;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("LetsGo/register")
public class RegisterController {
    private final UserService userService;

    public RegisterController(UserService userService){
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO newUser){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Mapping.userToUserResponseDTO(userService.createUser(newUser)));
    }
}
