package com.example.Project.Notifications.Dtos;

import com.example.Project.enums.NotificationChannel;
import com.example.Project.enums.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateNotificationRequest {

    @NotNull
    private Long shipmentId;

    @NotNull
    private Long customerId;

    @NotNull
    private NotificationChannel channel;

    @NotNull
    private NotificationType type;

    @NotBlank
    private String message;
}