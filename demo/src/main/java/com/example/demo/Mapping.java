package com.example.demo;

import com.example.demo.DTO.Account.AccountResponseDTO;
import com.example.demo.DTO.User.UserResponseDTO;
import com.example.demo.entity.Account;
import com.example.demo.entity.User;

public class Mapping {
    public static UserResponseDTO userToUserResponseDTO(User user){
        return new UserResponseDTO(user.getId(), user.getUsername(), user.getEmail());
    }

    public static AccountResponseDTO accountToAccountResponseDTO(Account account){
        return new AccountResponseDTO(account.getId(), account.getUser().getUsername(),
                account.getServiceName());
    }
}
