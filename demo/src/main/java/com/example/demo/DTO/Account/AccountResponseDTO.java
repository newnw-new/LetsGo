package com.example.demo.DTO.Account;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AccountResponseDTO {
    private long id;
    private String username;
    private String serviceName;
}
