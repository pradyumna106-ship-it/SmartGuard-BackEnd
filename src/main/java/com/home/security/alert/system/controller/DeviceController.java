package com.home.security.alert.system.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.home.security.alert.system.dto.DeviceDTO;
import com.home.security.alert.system.entity.Device;
import com.home.security.alert.system.enums.DeviceStatus;
import com.home.security.alert.system.service.DeviceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/devices")
@CrossOrigin("*")
public class DeviceController {

    @Autowired
    private DeviceService service;

    @PostMapping
    public ResponseEntity<?> createDevice(@RequestBody DeviceDTO dto) {
        Device saved = service.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<Device>> getAllDevices() {

        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDeviceById(@PathVariable String id) {

        Optional<Device> device = service.findById(id);

        if (device.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Device not found");
        }

        return ResponseEntity.ok(device.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateDevice(
            @PathVariable String id,
            @RequestBody DeviceDTO dto) {

        if (!service.existsById(id)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Device not found");
        }

        Device updated = service.updateDevice(id, dto);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDevice(@PathVariable String id) {

        if (!service.existsById(id)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Device not found");
        }

        service.deleteDevice(id);

        return ResponseEntity.ok("Device deleted successfully");
    }
    
    @GetMapping("/wifiConfig/{wifiConfigId}")
    public ResponseEntity<List<DeviceDTO>> getDevicesByWifiConfig(
            @PathVariable Long wifiConfigId) {

        List<Device> devices = service.findByWifiConfigId(wifiConfigId);

        List<DeviceDTO> dtos = new ArrayList<>();

        for (Device device : devices) {
            DeviceDTO dto = new DeviceDTO();
            dto.setId(device.getId());
            dto.setIp(device.getIp());
            dto.setLocation(device.getLocation());
            dto.setName(device.getName());
            dto.setStatus(device.getStatus().toString());
            dto.setWifiConfigId(device.getWifConfig().getId());

            dtos.add(dto);
        }

        return ResponseEntity.ok(dtos);
    }
    

    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<Device>> getDevicesByAccount(
            @PathVariable Long accountId) {

        return ResponseEntity.ok(
                service.findByAccountId(accountId)
        );
    }
}