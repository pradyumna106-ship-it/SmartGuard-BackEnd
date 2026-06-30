package com.home.security.alert.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.home.security.alert.system.entity.Device;
import com.home.security.alert.system.entity.WifiConfig;

public interface DeviceRepo extends JpaRepository<Device, String> {
	List<Device> findByAccountId(Long accountId);
	List<Device> findByWifiConfig(WifiConfig wificonfig);
}
