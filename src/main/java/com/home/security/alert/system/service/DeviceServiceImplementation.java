package com.home.security.alert.system.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.home.security.alert.system.dto.DeviceDTO;
import com.home.security.alert.system.entity.Account;
import com.home.security.alert.system.entity.Device;
import com.home.security.alert.system.entity.WifiConfig;
import com.home.security.alert.system.enums.DeviceStatus;
import com.home.security.alert.system.repository.AccountRepo;
import com.home.security.alert.system.repository.DeviceRepo;
import com.home.security.alert.system.repository.WifiConfigRepo;

@Service
public class DeviceServiceImplementation implements DeviceService {
    @Autowired private DeviceRepo repo;
    @Autowired private AccountRepo accountRepo;
    @Autowired private WifiConfigRepo wifiRepo;
    @Override
    public Device save(DeviceDTO dto) {
    	UUID userId = UUID.fromString(dto.getUserId());
    	List<Account> acclist = accountRepo.findByUserId(userId);
    	Device device = new Device();
    	for (Account acc: acclist) {
    		device.setId(dto.getId());
    		device.setIp(dto.getIp());
    		device.setAccount(acc);
    		device.setLocation(dto.getLocation());
    		device.setName(dto.getName());
    		device.setStatus(DeviceStatus.valueOf(dto.getStatus().trim().toUpperCase()));
    	}
        return repo.save(device);
    }

    @Override
    public Optional<Device> findById(String id) {
        Optional<Device> deviceop = repo.findById(id);
        if (deviceop.isEmpty()) {
            return Optional.empty();
        }
        return deviceop;
    }

    @Override
    public List<Device> findAll() {
        return repo.findAll();
    }

    @Override
    public Device updateDevice(String id, DeviceDTO dto) {
        Device existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found"));
        
        UUID userId = UUID.fromString(dto.getUserId());
    	List<Account> acclist = accountRepo.findByUserId(userId);
    	for (Account acc: acclist) {
    		existing.setId(dto.getId());
    		existing.setIp(dto.getIp());
    		existing.setAccount(acc);
    		existing.setLocation(dto.getLocation());
    		existing.setName(dto.getName());
    		existing.setStatus(DeviceStatus.valueOf(dto.getStatus().trim().toUpperCase()));
    	}
        
        return repo.save(existing);
    }

    @Override
    public void deleteDevice(String id) {
        repo.deleteById(id);
    }

    @Override
    public boolean existsById(String id) {
        return repo.existsById(id);
    }

    @Override
    public List<Device> findByAccountId(Long accountId) {
        return repo.findByAccountId(accountId);
    }

    @Override
    public List<Device> findByWifiConfigId(Long wifiConfigId) {

        Optional<WifiConfig> wifiOp = wifiRepo.findById(wifiConfigId);

        if (wifiOp.isEmpty()) {
            throw new RuntimeException("WifiConfig not found with id : " + wifiConfigId);
        }

        WifiConfig wifiConfig = wifiOp.get();

        System.out.println("Wifi Config : " + wifiConfig);

        List<Device> devices = repo.findByWifiConfig(wifiConfig);

        System.out.println("Devices : " + devices);

        return devices;
    }
}