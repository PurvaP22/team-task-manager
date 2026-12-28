package com.example.task.manager.repository;

import com.example.task.manager.entity.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityLogRepository
        extends JpaRepository<ActivityLog, Long> {

    List<ActivityLog> findTop20ByOrderByCreatedAtDesc();

    List<ActivityLog> findByUserEmail(
            String userEmail
    );
}