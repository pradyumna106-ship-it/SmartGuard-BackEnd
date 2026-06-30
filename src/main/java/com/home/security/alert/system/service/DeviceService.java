package com.home.security.alert.system.service;

import java.util.List;
import java.util.Optional;

import com.home.security.alert.system.dto.DeviceDTO;
import com.home.security.alert.system.entity.Device;

public interface DeviceService {
    Device save(DeviceDTO dto);

    Optional<Device> findById(String id);

    List<Device> findAll();

    Device updateDevice(String id, DeviceDTO dto);

    void deleteDevice(String id);

    boolean existsById(String id);

    List<Device> findByAccountId(Long accountId);
    
    List<Device> findByWifiConfigId(Long wificonfigId);
}
