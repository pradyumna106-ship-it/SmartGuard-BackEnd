package com.home.security.alert.system.service;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.home.security.alert.system.entity.Account;
import com.home.security.alert.system.entity.Notification;
import com.home.security.alert.system.repository.NotificationRepo;

@Service
public class NotificationServiceImplementation
        implements NotificationService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private NotificationRepo repo;

    private void saveNotification(
            String type,
            String title,
            String message,
            Account account) {

        Notification notification = new Notification();

        notification.setType(type);
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setReadStatus(false);
        notification.setTime(LocalDateTime.now().toString());
        notification.setAccount(account);

        repo.save(notification);
    }

    @Override
    public void sendEmail(
            String to,
            String subject,
            String body,
            Account account) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);

        saveNotification(
                "EMAIL",
                subject,
                body,
                account
        );
    }

    @Override
    public void sendMotionDetectedAlert(
            String to,
            String deviceName,
            String location,
            Account account) {

        String subject = "Motion Detected Alert";

        String body =
                "Motion detected by device " +
                deviceName +
                " at " +
                location;

        sendEmail(to, subject, body, account);
    }

    @Override
    public void sendCriticalAlert(
            String to,
            String deviceName,
            String location,
            String message,
            Account account) {

        String subject = "Critical Security Alert";

        String body =
                "Device: " + deviceName +
                "\nLocation: " + location +
                "\nMessage: " + message;

        sendEmail(to, subject, body, account);
    }

    @Override
    public void sendDeviceOfflineAlert(
            String to,
            String deviceName,
            Account account) {

        sendEmail(
                to,
                "Device Offline Alert",
                "Device " + deviceName + " is offline.",
                account
        );
    }

    @Override
    public void sendWelcomeEmail(
            String to,
            String fullName,
            Account account) {

        sendEmail(
                to,
                "Welcome to Smart Home Alert System",
                "Hello " + fullName + ",\n\nWelcome to our platform.",
                account
        );
    }
}