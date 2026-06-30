package com.home.security.alert.system.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.home.security.alert.system.dto.AlertDTO;
import com.home.security.alert.system.entity.Alert;
import com.home.security.alert.system.service.AlertService;
import com.home.security.alert.system.service.NotificationService;

@RestController
@RequestMapping("/alerts")
@CrossOrigin("*")
public class AlertController {

    @Autowired
    private AlertService service;
    @Autowired private NotificationService notificationService;
    @PostMapping
    public ResponseEntity<?> createAlert(@RequestBody AlertDTO dto) {

        Alert alert = service.createAlert(dto);

        // Send notification only for motion detected alerts
        if (alert.getMessage() != null &&
            alert.getMessage().toLowerCase().contains("motion")) {
            if (alert.getAccount() != null &&
                alert.getAccount().getUser() != null &&
                alert.getAccount().getUser().getEmail() != null) {
                String email = alert.getAccount().getUser().getEmail();
                String deviceName =
                        alert.getDevice() != null && alert.getDevice().getName() != null
                                ? alert.getDevice().getName()
                                : alert.getDevice().getId();
                String location =
                        alert.getLocation() != null
                                ? alert.getLocation()
                                : "Unknown Location";
                notificationService.sendMotionDetectedAlert(
                        email,
                        deviceName,
                        location,
                        alert.getAccount()
                );
            }
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(alert);
    }

    @GetMapping
    public ResponseEntity<List<AlertDTO>> getAllAlerts() {
    	List<Alert> list = service.findAll();
    	List<AlertDTO> dtos = new ArrayList<>();
    	for (Alert alert: list) {
    		AlertDTO dto = new AlertDTO();
    		dto.setAcknowledged(alert.isAcknowledged());
    		dto.setDeviceId(alert.getDevice().getId());
    		dto.setLocation(alert.getLocation());
    		dto.setMessage(alert.getMessage());
    		dto.setRssi(alert.getRssi());
    		dto.setSeverity(alert.getSeverity());
    		dto.setTimestamp(alert.getTimestamp());
    		dto.setUserId(alert.getAccount().getUser().getId().toString());
    		dtos.add(dto);
    	}
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAlertById(@PathVariable Long id) {

        Optional<Alert> alert = service.findById(id);

        if (alert.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Alert not found");
        }

        return ResponseEntity.ok(alert.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAlert(
            @PathVariable Long id,
            @RequestBody AlertDTO dto) {

        if (!service.existsById(id)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Alert not found");
        }

        Alert updated = service.updateAlert(id, dto);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAlert(@PathVariable Long id) {

        if (!service.existsById(id)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Alert not found");
        }

        service.deleteAlert(id);

        return ResponseEntity.ok("Alert deleted successfully");
    }

    @GetMapping("/device/{deviceId}")
    public ResponseEntity<List<AlertDTO>> getAlertsByDeviceId(
            @PathVariable String deviceId) {
    	List<Alert> list =  service.findByDeviceId(deviceId);
    	List<AlertDTO> dtos = new ArrayList<>();
    	for (Alert alert: list) {
    		AlertDTO dto = new AlertDTO();
    		dto.setAcknowledged(alert.isAcknowledged());
    		dto.setDeviceId(alert.getDevice().getId());
    		dto.setLocation(alert.getLocation());
    		dto.setMessage(alert.getMessage());
    		dto.setRssi(alert.getRssi());
    		dto.setSeverity(alert.getSeverity());
    		dto.setTimestamp(alert.getTimestamp());
    		dto.setUserId(alert.getAccount().getUser().getId().toString());
    		dtos.add(dto);
    	}
        return ResponseEntity.ok(
               dtos
        );
    }

    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<AlertDTO>> getAlertsByAccountId(
            @PathVariable Long accountId) {
    	List<Alert> list = service.findByAccountId(accountId);
    	List<AlertDTO> dtos = new ArrayList<>();
    	for (Alert alert: list) {
    		AlertDTO dto = new AlertDTO();
    		dto.setAcknowledged(alert.isAcknowledged());
    		dto.setDeviceId(alert.getDevice().getId());
    		dto.setLocation(alert.getLocation());
    		dto.setMessage(alert.getMessage());
    		dto.setRssi(alert.getRssi());
    		dto.setSeverity(alert.getSeverity());
    		dto.setTimestamp(alert.getTimestamp());
    		dto.setUserId(alert.getAccount().getUser().getId().toString());
    		dtos.add(dto);
    	}
        return ResponseEntity.ok(
                dtos
        );
    }

    @GetMapping("/acknowledged/{status}")
    public ResponseEntity<List<AlertDTO>> getAlertsByAcknowledged(
            @PathVariable boolean status) {
    	List<Alert> list = service.findByAcknowledged(status);
    	List<AlertDTO> dtos = new ArrayList<>();
    	for (Alert alert: list) {
    		AlertDTO dto = new AlertDTO();
    		dto.setAcknowledged(alert.isAcknowledged());
    		dto.setDeviceId(alert.getDevice().getId());
    		dto.setLocation(alert.getLocation());
    		dto.setMessage(alert.getMessage());
    		dto.setRssi(alert.getRssi());
    		dto.setSeverity(alert.getSeverity());
    		dto.setTimestamp(alert.getTimestamp());
    		dto.setUserId(alert.getAccount().getUser().getId().toString());
    		dtos.add(dto);
    	}
        return ResponseEntity.ok(
                dtos
        );
    }

    @PutMapping("/{id}/acknowledge")
    public ResponseEntity<?> acknowledgeAlert(
            @PathVariable Long id) {

        if (!service.existsById(id)) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Alert not found");
        }

        Alert alert = service.acknowledgeAlert(id);

        return ResponseEntity.ok(alert);
    }
}