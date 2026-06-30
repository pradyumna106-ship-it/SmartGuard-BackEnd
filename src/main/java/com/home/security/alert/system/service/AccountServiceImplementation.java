package com.home.security.alert.system.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.home.security.alert.system.entity.Account;
import com.home.security.alert.system.repository.AccountRepo;
@Service
public class AccountServiceImplementation implements AccountService {
	@Autowired
	private AccountRepo repo;

	@Override
	public Account createAccount(Account account) {
		// TODO Auto-generated method stub
		repo.save(account);
		return account;
	}

	@Override
	public Optional<Account> findById(Long id) {
		// TODO Auto-generated method stub
		Optional<Account> accountop = repo.findById(id);
		if (accountop.isEmpty()) {
			return Optional.empty();
		}
		return accountop;
	}

	@Override
	public List<Account> findAll() {
		// TODO Auto-generated method stub
		List<Account> accounts= repo.findAll();
		return accounts;
	}

	@Override
	public List<Account> findByUserId(UUID userId) {
		// TODO Auto-generated method stub
		List<Account> accounts = repo.findByUserId(userId);
		return accounts;
	}

	@Override
	public Account updateAccount(Long id, Account account) {
		// TODO Auto-generated method stub
		Optional<Account> accountop = repo.findById(id);
		if (accountop.isEmpty()) {
			return null;
		}
		Account updated = accountop.get();
		updated.setActive(account.isActive());
		updated.setUser(account.getUser());
		Account saved = repo.save(updated);
		return saved;
	}

	@Override
	public void deleteAccount(Long id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
	}

	@Override
	public boolean existsById(Long id) {
		// TODO Auto-generated method stub
		return repo.existsById(id);
	}

	@Override
	public Account updateAccount(UUID userId, Account account) {
		// TODO Auto-generated method stub
		List<Account> accountop = repo.findByUserId(userId);
		if (accountop.isEmpty()) {
			return null;
		}
		Account updated = accountop.getFirst();
		updated.setActive(account.isActive());
		updated.setUser(account.getUser());
		Account saved = repo.save(updated);
		return saved;
	}


}