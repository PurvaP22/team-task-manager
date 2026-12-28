package com.example.task.manager.service;

import com.example.task.manager.entity.Notification;
import com.example.task.manager.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(
            NotificationRepository notificationRepository) {

        this.notificationRepository = notificationRepository;
    }

    public Notification createNotification(
            String email,
            String title,
            String message) {

        Notification notification = new Notification();

        notification.setRecipientEmail(email);
        notification.setTitle(title);
        notification.setMessage(message);

        return notificationRepository.save(notification);
    }

    public List<Notification> getUserNotifications(
            String email) {

        return notificationRepository
                .findByRecipientEmail(email);
    }
}