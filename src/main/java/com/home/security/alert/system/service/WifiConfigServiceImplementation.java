package com.home.security.alert.system.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.home.security.alert.system.dto.DeviceSettingsDTO;
import com.home.security.alert.system.entity.Device;
import com.home.security.alert.system.entity.WifiConfig;
import com.home.security.alert.system.repository.DeviceRepo;
import com.home.security.alert.system.repository.WifiConfigRepo;
@Service
public class WifiConfigServiceImplementation implements WifiConfigService {
	@Autowired private WifiConfigRepo repo;
	@Autowired private DeviceRepo deviceRepo;
	@Override
	public WifiConfig save(DeviceSettingsDTO deviceSettingsDTO) {

	    WifiConfig wifiConfig = new WifiConfig();
	    wifiConfig.setSsid(deviceSettingsDTO.getWifiSSID());
	    wifiConfig.setPassword(deviceSettingsDTO.getWifiPassword());

	    List<Device> devices = new ArrayList<>();

	    for (String deviceId : deviceSettingsDTO.getDeviceIds()) {
	        Device device = deviceRepo.findById(deviceId)
	                .orElseThrow(() -> new RuntimeException("Device not found: " + deviceId));

	        // IMPORTANT: set owning side
	        device.setWifConfig(wifiConfig);

	        devices.add(device);
	    }

	    wifiConfig.setDevices(devices);

	    return repo.save(wifiConfig);
	}

	@Override
	public Optional<WifiConfig> findById(Long id) {
		// TODO Auto-generated method stub
		Optional<WifiConfig> wifiop = repo.findById(id);
		if(wifiop.isEmpty()) {
			return Optional.empty();
		}
		return wifiop;
	}

	@Override
	public List<WifiConfig> findAll() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public WifiConfig updateWifiConfig(Long id, DeviceSettingsDTO deviceSettingsDTO) {
		// TODO Auto-generated method stub
		WifiConfig wificonfig = repo.findById(id).get();
	    wificonfig.setSsid(deviceSettingsDTO.getWifiSSID());
	    wificonfig.setPassword(deviceSettingsDTO.getWifiPassword());
	    List<Device> devices = new ArrayList<>();
	    for (String deviceId : deviceSettingsDTO.getDeviceIds()) {
	        Device device = deviceRepo.findById(deviceId)
	                .orElseThrow(() -> new RuntimeException("Device not found: " + deviceId));
	        // IMPORTANT: set owning side
	        device.setWifConfig(wificonfig);
	        devices.add(device);
	    }
	    wificonfig.setDevices(devices);
	    return repo.save(wificonfig);
	}

	@Override
	public void deleteWifiConfig(Long id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
	}

	@Override
	public boolean existsById(Long id) {
		// TODO Auto-generated method stub
		return repo.existsById(id);
	}


}
