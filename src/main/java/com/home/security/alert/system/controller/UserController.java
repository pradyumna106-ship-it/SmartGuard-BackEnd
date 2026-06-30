package com.home.security.alert.system.controller;

import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.home.security.alert.system.dto.JwtResponse;
import com.home.security.alert.system.dto.LoginRequest;
import com.home.security.alert.system.dto.RegisterRequest;
import com.home.security.alert.system.entity.Account;
import com.home.security.alert.system.entity.User;
import com.home.security.alert.system.service.AccountService;
import com.home.security.alert.system.service.UserService;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService service;
    @Autowired
    private AccountService accountService;
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest request) {
        if (service.existsByEmail(request.getEmail())) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Email already exists");
        }

        User user = service.registerUser(request);
        Account account = new Account();
        account.setActive(true);
        account.setUser(user);
        accountService.createAccount(account);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        JwtResponse response = service.login(request);

        if (response == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid email or password");
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable UUID id) {

        Optional<User> user = service.findById(id);

        if (user.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("User not found");
        }

        return ResponseEntity.ok(user.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(
            @PathVariable UUID id,
            @RequestBody RegisterRequest request) {

        User updatedUser = service.updateProfile(id, request);

        if (updatedUser == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("User not found");
        }
        Account acc = new Account();
        acc.setUser(updatedUser);
        Account account = accountService.updateAccount(id, acc);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/{userId}/accounts/{accountId}")
    public ResponseEntity<?> deleteUser(@PathVariable UUID userId,@PathVariable Long accountId) {

        Optional<User> user = service.findById(userId);
        if (user.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("User not found");
        }
        if (!accountService.existsById(accountId)) {
            return ResponseEntity.notFound().build();
        }

        accountService.deleteAccount(accountId);
        service.deleteUser(userId);

        return ResponseEntity.ok("User deleted successfully");
    }
    
    @GetMapping("/{userId}/accounts")
    public ResponseEntity<?> getAccountsByUser(@PathVariable UUID userId) {
        return ResponseEntity.ok(accountService.findByUserId(userId));
    }
    
    @PutMapping("/{userId}/accounts/{accountId}")
    public ResponseEntity<?> updateAccount(
            @PathVariable Long accountId,
            @RequestBody Account account) {

        if (!accountService.existsById(accountId)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                accountService.updateAccount(accountId, account));
    }
    
}