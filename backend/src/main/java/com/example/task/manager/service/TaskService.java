package com.example.task.manager.service;

import com.example.task.manager.dto.CreateTaskRequest;
import com.example.task.manager.entity.Project;
import com.example.task.manager.entity.Task;
import com.example.task.manager.repository.ProjectRepository;
import com.example.task.manager.repository.TaskRepository;
import com.example.task.manager.repository.UserRepository;

import com.example.task.manager.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final ActivityLogService activityLogService;
    private final NotificationService notificationService;
    private final UserRepository userRepository;
    public TaskService(
            TaskRepository taskRepository,
            ProjectRepository projectRepository,
            ActivityLogService activityLogService,
            NotificationService notificationService, 
            UserRepository userRepository){
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.activityLogService = activityLogService;
        this.notificationService= notificationService;
        this.userRepository=userRepository;
    }

    public Task createTask(
            CreateTaskRequest request) {
        Project project =
                projectRepository.findById(
                        request.getProjectId())
                        .orElseThrow();

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(
                request.getDescription());

        task.setAssignedTo(
                request.getAssignedTo());

        task.setStatus(
                request.getStatus());

        task.setPriority(
                request.getPriority());

        task.setDueDate(
                request.getDueDate());

        task.setProject(project);

        Task savedTask =
                taskRepository.save(task);
          notificationService.createNotification(
        request.getAssignedTo(),
        "New Task Assigned",
        "You have been assigned task: "
        + request.getTitle()
        );
        activityLogService.log(
                request.getAssignedTo(),
                "TASK_CREATED",
                "TASK",
                savedTask.getId()
        );

        return savedTask;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public List<Task> getMemberTasks(
            String email) {

        return taskRepository
                .findByAssignedTo(email);
    }

    public Task updateStatus(Long id, String status) {

    Task task = taskRepository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Task not found"));

    String oldStatus = task.getStatus();

    task.setStatus(status);

    Task updatedTask = taskRepository.save(task);

    if ("COMPLETED".equalsIgnoreCase(status)
            && !"COMPLETED".equalsIgnoreCase(oldStatus)) {

        String memberEmail = task.getAssignedTo();

        List<User> admins = userRepository.findByRole("ADMIN");

        for (User admin : admins) {

            notificationService.createNotification(
                    admin.getEmail(),
                    "Task Completed",
                    memberEmail + " completed task: " + task.getTitle()
            );
        }
    }

    return updatedTask;
}

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}