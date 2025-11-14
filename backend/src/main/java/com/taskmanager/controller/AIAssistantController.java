package com.taskmanager.controller;

import com.taskmanager.entity.Task;
import com.taskmanager.entity.User;
import com.taskmanager.service.AIAssistantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ai")
public class AIAssistantController {
    @Autowired
    private AIAssistantService aiAssistantService;

    @GetMapping("/prioritize")
    public List<Task> suggestPrioritization(@AuthenticationPrincipal User user) {
        return aiAssistantService.suggestTaskPrioritization(user);
    }

    @GetMapping("/generate-description")
    public String generateDescription(@RequestParam String title) {
        return aiAssistantService.generateTaskDescription(title);
    }
}