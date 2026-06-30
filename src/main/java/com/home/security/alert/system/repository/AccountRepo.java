package com.home.security.alert.system.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.home.security.alert.system.entity.Account;

public interface AccountRepo extends JpaRepository<Account, Long> {
	List<Account> findByUserId(UUID userId);
}
