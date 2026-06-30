package com.home.security.alert.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.home.security.alert.system.entity.Alert;

public interface AlertRepo extends JpaRepository<Alert, Long> {
    List<Alert> findByDeviceId(String deviceId);

    List<Alert> findByAccountId(Long accountId);

    List<Alert> findByAcknowledged(boolean acknowledged);
}
