package com.home.security.alert.system.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.home.security.alert.system.entity.User;

public interface UserRepo extends JpaRepository<User, UUID> {
	Optional<User> findByEmail(String email);
}
