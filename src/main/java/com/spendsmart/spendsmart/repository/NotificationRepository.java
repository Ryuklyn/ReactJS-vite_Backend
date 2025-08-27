package com.spendsmart.spendsmart.repository;

import com.spendsmart.spendsmart.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Integer> {
}
