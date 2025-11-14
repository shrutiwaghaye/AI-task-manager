package com.taskmanager.service;

import com.taskmanager.entity.ReminderConfig;
import com.taskmanager.entity.User;
import com.taskmanager.repository.ReminderConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConfigService {
    @Autowired
    private ReminderConfigRepository reminderConfigRepository;

    public ReminderConfig getReminderConfig(User user) {
        return reminderConfigRepository.findByUser(user)
                .orElseGet(() -> {
                    ReminderConfig config = new ReminderConfig();
                    config.setUser(user);
                    config.setEmailNotifications(true);
                    config.setPushNotifications(true);
                    config.setReminderHoursBefore(24);
                    return reminderConfigRepository.save(config);
                });
    }

    public ReminderConfig updateReminderConfig(User user, ReminderConfig configDetails) {
        ReminderConfig config = reminderConfigRepository.findByUser(user)
                .orElseGet(() -> {
                    ReminderConfig newConfig = new ReminderConfig();
                    newConfig.setUser(user);
                    return newConfig;
                });
        
        config.setEmailNotifications(configDetails.isEmailNotifications());
        config.setPushNotifications(configDetails.isPushNotifications());
        config.setReminderHoursBefore(configDetails.getReminderHoursBefore());
        
        return reminderConfigRepository.save(config);
    }
}