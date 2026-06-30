package com.home.security.alert.system.service;

import com.home.security.alert.system.entity.Account;

public interface NotificationService {

    void sendEmail(
            String to,
            String subject,
            String body,
            Account account
    );

    void sendMotionDetectedAlert(
            String to,
            String deviceName,
            String location,
            Account account
    );

    void sendCriticalAlert(
            String to,
            String deviceName,
            String location,
            String message,
            Account account
    );

    void sendDeviceOfflineAlert(
            String to,
            String deviceName,
            Account account
    );

    void sendWelcomeEmail(
            String to,
            String fullName,
            Account account
    );
}