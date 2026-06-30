package com.home.security.alert.system.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.home.security.alert.system.dto.AlertDTO;
import com.home.security.alert.system.entity.Account;
import com.home.security.alert.system.entity.Alert;
import com.home.security.alert.system.entity.Device;
import com.home.security.alert.system.repository.AccountRepo;
import com.home.security.alert.system.repository.AlertRepo;
import com.home.security.alert.system.repository.DeviceRepo;
@Service
public class AlertServiceImplementation implements AlertService {
	@Autowired private DeviceRepo deviceRepo;
	@Autowired private AccountRepo accountRepo;
	@Autowired private AlertRepo repo;
	@Override
	public Alert createAlert(AlertDTO dto) {
		// TODO Auto-generated method stub
		Device device = deviceRepo.findById(dto.getDeviceId())
		        .orElseThrow(() -> new RuntimeException("Device not found"));
		List<Account> accountList = accountRepo.findByUserId(UUID.fromString(dto.getUserId()));
		Account account = accountList.getFirst();
		Alert alert = new Alert();
		alert.setAccount(account);
		alert.setAcknowledged(dto.isAcknowledged());
		alert.setDevice(device);
		alert.setLocation(dto.getLocation());
		alert.setMessage(dto.getMessage());
		alert.setRssi(dto.getRssi());
		alert.setSeverity(dto.getSeverity());
		alert.setTimestamp(dto.getTimestamp());
		return repo.save(alert);
	}

	@Override
	public Optional<Alert> findById(Long id) {
	    return repo.findById(id);
	}

	@Override
	public List<Alert> findAll() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Alert updateAlert(Long id, AlertDTO dto) {

	    Alert alert = repo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Alert not found"));

	    Device device = deviceRepo.findById(dto.getDeviceId())
	            .orElseThrow(() -> new RuntimeException("Device not found"));

	    List<Account> accountList = accountRepo.findByUserId(UUID.fromString(dto.getUserId()));
		Account account = accountList.getFirst();

	    alert.setSeverity(dto.getSeverity());
	    alert.setMessage(dto.getMessage());
	    alert.setDevice(device);
	    alert.setLocation(dto.getLocation());
	    alert.setRssi(dto.getRssi());
	    alert.setTimestamp(dto.getTimestamp());
	    alert.setAcknowledged(dto.isAcknowledged());
	    alert.setAccount(account);

	    return repo.save(alert);
	}

	@Override
	public void deleteAlert(Long id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
	}

	@Override
	public boolean existsById(Long id) {
		// TODO Auto-generated method stub
		return repo.existsById(id);
	}

	@Override
	public List<Alert> findByDeviceId(String deviceId) {
		// TODO Auto-generated method stub
		return repo.findByDeviceId(deviceId);
	}

	@Override
	public List<Alert> findByAccountId(Long accountId) {
		// TODO Auto-generated method stub
		return repo.findByAccountId(accountId);
	}

	@Override
	public List<Alert> findByAcknowledged(boolean acknowledged) {
		// TODO Auto-generated method stub
		return repo.findByAcknowledged(acknowledged);
	}

	@Override
	public Alert acknowledgeAlert(Long id) {

	    Alert alert = repo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Alert not found"));

	    alert.setAcknowledged(true);

	    return repo.save(alert);
	}

}
