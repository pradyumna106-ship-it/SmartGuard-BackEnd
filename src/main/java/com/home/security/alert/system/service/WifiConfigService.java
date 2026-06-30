package com.home.security.alert.system.service;

import java.util.List;
import java.util.Optional;

import com.home.security.alert.system.dto.DeviceSettingsDTO;
import com.home.security.alert.system.entity.WifiConfig;

public interface WifiConfigService {

    WifiConfig save(DeviceSettingsDTO deviceSettingsDTO);

    Optional<WifiConfig> findById(Long id);

    List<WifiConfig> findAll();

    WifiConfig updateWifiConfig(Long id, DeviceSettingsDTO deviceSettingsDTO);

    void deleteWifiConfig(Long id);

    boolean existsById(Long id);

}