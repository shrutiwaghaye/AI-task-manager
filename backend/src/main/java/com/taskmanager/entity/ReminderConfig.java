package com.taskmanager.entity;

import jakarta.persistence.*;

@Entity
public class ReminderConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private boolean emailNotifications;
    private boolean pushNotifications;
    private int reminderHoursBefore;
    
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public boolean isEmailNotifications() { return emailNotifications; }
    public void setEmailNotifications(boolean emailNotifications) { this.emailNotifications = emailNotifications; }
    public boolean isPushNotifications() { return pushNotifications; }
    public void setPushNotifications(boolean pushNotifications) { this.pushNotifications = pushNotifications; }
    public int getReminderHoursBefore() { return reminderHoursBefore; }
    public void setReminderHoursBefore(int reminderHoursBefore) { this.reminderHoursBefore = reminderHoursBefore; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}