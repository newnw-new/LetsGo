package com.example.demo.service;

import com.example.demo.DTO.Account.AccountRequestDTO;
import com.example.demo.entity.Account;
import com.example.demo.repository.AccountRepository;
import com.example.demo.entity.User;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AccountService(AccountRepository accountRepository,
                          UserService userService,
                          PasswordEncoder passwordEncoder) {
        this.accountRepository = accountRepository;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Account createAccount(long userId, AccountRequestDTO newAccount) {
        User user = userService.getUserByUserId(userId);
        Account account = new Account();
        account.setUser(user);
        account.setServiceName(newAccount.getServiceName());
        account.setLogin(newAccount.getLogin());
        account.setPassword(passwordEncoder.encode(newAccount.getPassword()));
        return accountRepository.save(account);
    }

    public Account getAccountById(long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Account not found"));
    }

    public Account getUserAccountById(long id, long userId){
        return accountRepository.findByIdAndUserId(id, userId)
                .orElseThrow(()->new EntityNotFoundException("User doesn't has this account"));
    }

    public Page<Account> getAccounts(Pageable pageable) {return accountRepository.findAll(pageable);}

    public Page<Account> getUserAccountsByUserId(long userId, Pageable pageable){
        return accountRepository.findByUserId(userId, pageable);
    }

    public void deleteAccountById(long accountId) {
        accountRepository.deleteById(accountId);
    }

    public void deleteAccountsByUserId(long userId){accountRepository.deleteAccountsByUserId(userId);}

    @Transactional
    public Account putAccountById(long id, AccountRequestDTO updatedAccount){
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Account not found"));
        account.setLogin(updatedAccount.getLogin());
        account.setPassword(updatedAccount.getPassword());
        account.setServiceName(passwordEncoder.encode(updatedAccount.getServiceName()));
        accountRepository.save(account);
        return account;
    }

    @Transactional
    public Account patchAccountById(long id, Map<String, Object> updates){
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Account not found"));
        updates.forEach((key, value) -> {
            switch (key) {
                case "service":
                    if (value != null) account.setServiceName((String) value);
                    break;
                case "login":
                    if (value != null) account.setLogin((String) value);
                    break;
                case "password":
                    if (value != null) account.setPassword(passwordEncoder.encode((String) value));
                    break;
                default:
                    throw new IllegalArgumentException("Invalid field: " + key);
            }
        });
        accountRepository.save(account);
        return account;
    }
}
