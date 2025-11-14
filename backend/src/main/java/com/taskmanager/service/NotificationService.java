package com.taskmanager.service;

import com.taskmanager.entity.Task;
import com.taskmanager.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    @Autowired
    private JavaMailSender mailSender;
    
    public void sendTaskReminder(User user, Task task) {
        if (user.getReminderConfig().isEmailNotifications()) {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(user.getEmail());
            message.setSubject("Task Reminder: " + task.getTitle());
            message.setText("Your task '" + task.getTitle() + "' is due on " + task.getDueDate());
            mailSender.send(message);
        }
        
        // In a real app, you would also implement push notifications here
    }
}