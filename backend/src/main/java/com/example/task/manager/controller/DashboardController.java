package com.example.task.manager.controller;

import com.example.task.manager.dto.DashboardResponse;
import com.example.task.manager.service.DashboardService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin("*")
public class DashboardController {

    private final DashboardService
            dashboardService;

    public DashboardController(
            DashboardService dashboardService) {

        this.dashboardService =
                dashboardService;
    }

    @GetMapping
    public DashboardResponse dashboard() {

        return dashboardService
                .getDashboard();
    }
}