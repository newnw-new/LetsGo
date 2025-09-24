package com.example.demo.DTO.User;

import com.example.demo.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UserResponseDTO {
    private long id;
    private String username;
    private String email;
}
