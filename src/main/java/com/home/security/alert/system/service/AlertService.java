package com.home.security.alert.system.service;

import java.util.List;
import java.util.Optional;

import com.home.security.alert.system.dto.AlertDTO;
import com.home.security.alert.system.entity.Alert;

public interface AlertService {

    Alert createAlert(AlertDTO alertdto);

    Optional<Alert> findById(Long id);

    List<Alert> findAll();

    Alert updateAlert(Long id, AlertDTO alertdto);

    void deleteAlert(Long id);

    boolean existsById(Long id);

    List<Alert> findByDeviceId(String deviceId);

    List<Alert> findByAccountId(Long accountId);

    List<Alert> findByAcknowledged(boolean acknowledged);

    Alert acknowledgeAlert(Long id);
}
