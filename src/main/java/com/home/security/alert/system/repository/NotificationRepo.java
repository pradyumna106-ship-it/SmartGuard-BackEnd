package com.home.security.alert.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.home.security.alert.system.entity.Notification;

public interface NotificationRepo extends JpaRepository<Notification, Long> {

}
