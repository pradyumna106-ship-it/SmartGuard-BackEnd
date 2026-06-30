package com.home.security.alert.system.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.home.security.alert.system.dto.DeviceSettingsDTO;
import com.home.security.alert.system.entity.WifiConfig;
import com.home.security.alert.system.service.WifiConfigService;

@RestController
@RequestMapping("/wifi")
@CrossOrigin("*")
public class WifiConfigController {

    @Autowired
    private WifiConfigService service;


    @PostMapping
    public ResponseEntity<?> createWifiConfig(
            @RequestBody DeviceSettingsDTO dto) {

        WifiConfig wifiConfig = service.save(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(wifiConfig);
    }

    @GetMapping
    public ResponseEntity<List<WifiConfig>> getAllWifiConfigs() {

        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getWifiConfigById(
            @PathVariable Long id) {

        Optional<WifiConfig> wifiConfig = service.findById(id);

        if (wifiConfig.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("WiFi configuration not found");
        }

        return ResponseEntity.ok(wifiConfig.get());
    }


    @PutMapping("/{id}")
    public ResponseEntity<?> updateWifiConfig(
            @PathVariable Long id,
            @RequestBody DeviceSettingsDTO dto) {

        if (!service.existsById(id)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("WiFi configuration not found");
        }

        WifiConfig updated =
                service.updateWifiConfig(id, dto);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteWifiConfig(
            @PathVariable Long id) {

        if (!service.existsById(id)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("WiFi configuration not found");
        }

        service.deleteWifiConfig(id);

        return ResponseEntity.ok(
                "WiFi configuration deleted successfully");
    }
}