package com.example.demo.controller;

import com.example.demo.DTO.Account.AccountResponseDTO;
import com.example.demo.DTO.User.UserResponseDTO;
import com.example.demo.Mapping;
import com.example.demo.service.AccountService;
import com.example.demo.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("LetsGo/admin")
public class AdminController {
    private final UserService userService;
    private final AccountService accountService;

    public AdminController(UserService userService, AccountService accountService){
        this.userService = userService;
        this.accountService = accountService;
    }

    @GetMapping("/users")
    public ResponseEntity<Page<UserResponseDTO>> getUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        return ResponseEntity.ok(userService.getUsers(PageRequest.of(page, size))
                .map(Mapping::userToUserResponseDTO));
    }

    @GetMapping("/accounts")
    public ResponseEntity<Page<AccountResponseDTO>> getAccounts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        return ResponseEntity.ok(accountService.getAccounts(PageRequest.of(page, size))
                .map(Mapping::accountToAccountResponseDTO));
    }

    @DeleteMapping("/users/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable long userId){
        userService.deleteUserById(userId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("accounts/{accountId}")
    public ResponseEntity<Void> deleteAccount(@PathVariable long accountId){
        accountService.deleteAccountById(accountId);
        return ResponseEntity.noContent().build();
    }

}
