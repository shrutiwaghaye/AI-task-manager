package com.taskmanager.scheduler;

import com.taskmanager.entity.Task;
import com.taskmanager.entity.User;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class ReminderScheduler {
    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private NotificationService notificationService;

    @Scheduled(fixedRate = 3600000) // Run every hour
    public void checkForDueTasks() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime reminderTime = now.plusHours(1); // Tasks due in the next hour
        
        List<Task> dueTasks = taskRepository.findByDueDateBetween(now, reminderTime);
        
        for (Task task : dueTasks) {
            if (!task.isCompleted()) {
                User user = task.getUser();
                notificationService.sendTaskReminder(user, task);
            }
        }
    }
}