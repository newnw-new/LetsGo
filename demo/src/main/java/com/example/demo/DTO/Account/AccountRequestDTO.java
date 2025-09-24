package com.example.demo.DTO.Account;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AccountRequestDTO {

    @NotBlank
    private String serviceName;

    @NotBlank
    private String login;

    @NotBlank
    private String password;
}
