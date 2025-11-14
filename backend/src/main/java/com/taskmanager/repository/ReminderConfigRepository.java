package com.taskmanager.repository;

import com.taskmanager.entity.ReminderConfig;
import com.taskmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ReminderConfigRepository extends JpaRepository<ReminderConfig, Long> {
    Optional<ReminderConfig> findByUser(User user);
}