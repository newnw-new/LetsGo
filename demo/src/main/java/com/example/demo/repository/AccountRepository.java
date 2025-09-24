package com.example.demo.repository;

import com.example.demo.entity.Account;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Page<Account> findByUserId(long userId, Pageable pageable);
    void deleteAccountsByUserId(long userId);
    Optional<Account> findByIdAndUserId(long id, long userId);
}
