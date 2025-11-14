package com.taskmanager.controller;

import com.taskmanager.entity.ReminderConfig;
import com.taskmanager.entity.User;
import com.taskmanager.service.ConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
    @Autowired
    private ConfigService configService;

    @GetMapping("/config")
    public ReminderConfig getNotificationConfig(@AuthenticationPrincipal User user) {
        return configService.getReminderConfig(user);
    }

    @PutMapping("/config")
    public ReminderConfig updateNotificationConfig(
            @RequestBody ReminderConfig config,
            @AuthenticationPrincipal User user) {
        return configService.updateReminderConfig(user, config);
    }
}