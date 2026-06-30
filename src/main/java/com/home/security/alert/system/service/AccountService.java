package com.home.security.alert.system.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.home.security.alert.system.entity.Account;

public interface AccountService {

    Account createAccount(Account account);

    Optional<Account> findById(Long id);

    List<Account> findAll();

    List<Account> findByUserId(UUID userId);

    Account updateAccount(Long id, Account account);
    
    Account updateAccount(UUID userId, Account account);

    void deleteAccount(Long id);

    boolean existsById(Long id);

}