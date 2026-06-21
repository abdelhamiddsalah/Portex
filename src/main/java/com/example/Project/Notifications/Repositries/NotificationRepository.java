package com.example.Project.Notifications.Repositries;

import com.example.Project.Notifications.Entities.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification,Long> {
}
