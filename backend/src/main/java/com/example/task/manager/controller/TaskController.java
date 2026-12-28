package com.example.task.manager.controller;

import com.example.task.manager.dto.CreateTaskRequest;
import com.example.task.manager.entity.Task;
import com.example.task.manager.service.TaskService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@CrossOrigin("*")
public class TaskController {

    private final TaskService taskService;

    public TaskController(
            TaskService taskService) {

        this.taskService = taskService;
    }

    @PostMapping("/create")
    public Task createTask(
            @RequestBody CreateTaskRequest request) {

        return taskService.createTask(request);
    }

    @GetMapping("/all")
    public List<Task> getAllTasks() {

        return taskService.getAllTasks();
    }

    @GetMapping("/member/{email}")
    public List<Task> getMemberTasks(
            @PathVariable String email) {

        return taskService
                .getMemberTasks(email);
    }

    @PutMapping("/status/{id}")
    public Task updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return taskService
                .updateStatus(id,status);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteTask(
            @PathVariable Long id) {

        taskService.deleteTask(id);
    }
}