package com.example.task.manager.controller;

import com.example.task.manager.entity.ActivityLog;
import com.example.task.manager.repository.ActivityLogRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/activities")
@CrossOrigin("*")
public class ActivityLogController {

    private final ActivityLogRepository
            activityLogRepository;

    public ActivityLogController(
            ActivityLogRepository
                    activityLogRepository) {

        this.activityLogRepository =
                activityLogRepository;
    }

    @GetMapping
    public List<ActivityLog>
    getRecentActivities() {

        return activityLogRepository
                .findTop20ByOrderByCreatedAtDesc();
    }
}