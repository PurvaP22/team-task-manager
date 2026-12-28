package com.example.task.manager.service;

import com.example.task.manager.entity.ActivityLog;
import com.example.task.manager.repository.ActivityLogRepository;
import org.springframework.stereotype.Service;

@Service
public class ActivityLogService {

    private final ActivityLogRepository activityLogRepository;

    public ActivityLogService(
            ActivityLogRepository activityLogRepository) {

        this.activityLogRepository = activityLogRepository;
    }

    public void log(
            String email,
            String action,
            String entityType,
            Long entityId) {

        ActivityLog log = new ActivityLog();

        log.setUserEmail(email);
        log.setAction(action);
        log.setEntityType(entityType);
        log.setEntityId(entityId);

        activityLogRepository.save(log);
    }
}