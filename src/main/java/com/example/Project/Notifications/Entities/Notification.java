package com.example.Project.Notifications.Entities;
import com.example.Project.enums.NotificationChannel;
import com.example.Project.enums.NotificationStatus;
import com.example.Project.enums.NotificationType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.time.LocalDateTime;

@Entity
public class Notification {

    private Long id;

    private Long shipmentId;

    private Long customerId;

    @Enumerated(EnumType.STRING)
    private NotificationChannel channel;

    @Enumerated(EnumType.STRING)
    private NotificationType type;

    private String message;

    @Enumerated(EnumType.STRING)
    private NotificationStatus status;

    private LocalDateTime sentAt;
}