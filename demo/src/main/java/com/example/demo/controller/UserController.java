package com.example.demo.controller;

import com.example.demo.DTO.Account.AccountRequestDTO;
import com.example.demo.DTO.Account.AccountResponseDTO;
import com.example.demo.DTO.User.UserResponseDTO;
import com.example.demo.DTO.User.UserRequestDTO;
import com.example.demo.Mapping;
import com.example.demo.entity.Account;
import com.example.demo.entity.User;
import com.example.demo.service.AccountService;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("LetsGo/me")
public class UserController {
    private final UserService userService;
    private final AccountService accountService;

    public UserController(UserService userService, AccountService accountService) {
        this.userService = userService;
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<AccountResponseDTO> createUserAccount(@Valid @RequestBody AccountRequestDTO newAccount){
        Account account = accountService.createAccount(getCurrentUserId(), newAccount);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Mapping.accountToAccountResponseDTO(account));
    }

    @GetMapping
    public ResponseEntity<UserResponseDTO> getUser(){
        User user = userService.getUserByUserId(getCurrentUserId());
        return ResponseEntity.ok(Mapping.userToUserResponseDTO(user));
    }

    @GetMapping("{accountId}")
    public ResponseEntity<AccountResponseDTO> getUserAccountById(@PathVariable long accountId){
        Account account = accountService.getUserAccountById(accountId, getCurrentUserId());
        return ResponseEntity.ok(Mapping.accountToAccountResponseDTO(account));
    }

    @GetMapping("/accounts")
    public ResponseEntity<Page<AccountResponseDTO>> getUserAccounts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size){
        return ResponseEntity.ok(accountService.getUserAccountsByUserId(
                getCurrentUserId(),
                PageRequest.of(page, size)).map(Mapping::accountToAccountResponseDTO));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteUser(){
        userService.deleteUserByUsername(getCurrentUserId());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{accountId}")
    public ResponseEntity<Void> deleteUserAccount(@PathVariable long accountId){
        accountService.getUserAccountById(accountId, getCurrentUserId());
        accountService.deleteAccountById(accountId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/accounts")
    public ResponseEntity<Void> deleteUserAccounts(){
        accountService.deleteAccountsByUserId(getCurrentUserId());
        return ResponseEntity.noContent().build();
    }

    @PutMapping
    public ResponseEntity<UserResponseDTO> putUser(@Valid @RequestBody UserRequestDTO updatedUser){
        User user = userService.putUserByUserId(getCurrentUserId(),
                updatedUser);
        return ResponseEntity.ok(Mapping.userToUserResponseDTO(user));
    }

    @PutMapping("/{accountId}")
    public ResponseEntity<AccountResponseDTO> putAccount(@PathVariable long accountId,
                                              @Valid @RequestBody AccountRequestDTO updateAccount){
        accountService.getUserAccountById(accountId, getCurrentUserId());
        Account putAccount = accountService.putAccountById(accountId, updateAccount);
        return ResponseEntity
                .ok(Mapping.accountToAccountResponseDTO(putAccount));
    }

    @PatchMapping
    public ResponseEntity<UserResponseDTO> patchUser(@RequestBody Map<String, Object> updates){
        User user = userService.patchUserByUserId(getCurrentUserId(),
                updates);
        return ResponseEntity.ok(Mapping.userToUserResponseDTO(user));
    }

    @PatchMapping("/{accountId}")
    public ResponseEntity<AccountResponseDTO> patchUserAccount(@PathVariable long accountId,
                                              @RequestBody Map<String, Object> updates){
        accountService.getUserAccountById(accountId, getCurrentUserId());
        Account patchAccount = accountService.patchAccountById(accountId, updates);
        return ResponseEntity.ok(Mapping.accountToAccountResponseDTO(patchAccount));
    }

    private long getCurrentUserId(){
        return Long.parseLong(SecurityContextHolder.getContext().getAuthentication().getName());
    }
}
