package com.taskmanager.service;

import com.taskmanager.entity.Task;
import com.taskmanager.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AIAssistantService {
    @Autowired
    private TaskService taskService;

    public List<Task> suggestTaskPrioritization(User user) {
        List<Task> tasks = taskService.getAllTasksForUser(user);
        // Simple prioritization logic - in a real app, this would use AI
        tasks.sort((t1, t2) -> {
            if (t1.getDueDate().isBefore(t2.getDueDate())) return -1;
            if (t1.getDueDate().isAfter(t2.getDueDate())) return 1;
            return 0;
        });
        return tasks;
    }

    public String generateTaskDescription(String title) {
        // In a real app, this would call an AI service
        return "This is an AI-generated description for: " + title;
    }
}