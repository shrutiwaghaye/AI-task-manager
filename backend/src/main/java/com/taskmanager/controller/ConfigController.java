package com.taskmanager.controller;

import com.taskmanager.entity.User;
import com.taskmanager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/config")
public class ConfigController {
    @Autowired
    private TaskService taskService;

    @GetMapping("/dashboard")
    public Map<String, Object> getDashboardConfig(@AuthenticationPrincipal User user) {
        Map<String, Object> config = new HashMap<>();
        
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime weekEnd = now.plusDays(7);
        
        config.put("upcomingTasks", taskService.getUpcomingTasks(user, now, weekEnd));
        config.put("completedTasks", taskService.getAllTasksForUser(user).stream()
                .filter(Task::isCompleted).count());
        config.put("pendingTasks", taskService.getAllTasksForUser(user).stream()
                .filter(task -> !task.isCompleted()).count());
        
        return config;
    }
}