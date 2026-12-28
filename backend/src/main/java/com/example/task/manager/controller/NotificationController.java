package com.example.task.manager.controller;

import com.example.task.manager.entity.Notification;
import com.example.task.manager.service.NotificationService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@CrossOrigin("*")
public class NotificationController {

    private final NotificationService
            notificationService;

    public NotificationController(
            NotificationService
                    notificationService) {

        this.notificationService =
                notificationService;
    }

    @GetMapping("/{email}")
    public List<Notification>
    getUserNotifications(
            @PathVariable String email) {

        return notificationService
                .getUserNotifications(
                        email);
    }
}