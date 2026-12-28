package com.example.task.manager.service;

import com.example.task.manager.dto.DashboardResponse;
import com.example.task.manager.repository.ProjectRepository;
import com.example.task.manager.repository.TaskRepository;
import com.example.task.manager.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public DashboardService(
            ProjectRepository projectRepository,
            TaskRepository taskRepository,
            UserRepository userRepository) {

        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public DashboardResponse getDashboard() {

        DashboardResponse response =
                new DashboardResponse();

        response.setTotalProjects(
                projectRepository.count());

        response.setTotalTasks(
                taskRepository.count());

        response.setCompletedTasks(
                taskRepository.countByStatus(
                        "COMPLETED"));

        response.setPendingTasks(
                taskRepository.count()
                        - taskRepository
                        .countByStatus(
                                "COMPLETED"));

        response.setTotalMembers(
                userRepository
                        .findByRole("MEMBER")
                        .size());

        return response;
    }
}