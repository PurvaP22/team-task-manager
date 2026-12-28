package com.example.task.manager.service;

import com.example.task.manager.dto.MemberWorkloadResponse;
import com.example.task.manager.entity.User;
import com.example.task.manager.repository.TaskRepository;
import com.example.task.manager.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    public UserService(
            UserRepository userRepository,
            TaskRepository taskRepository) {

        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
    }

    public List<MemberWorkloadResponse> getMembers() {

        return userRepository.findByRole("MEMBER")
                .stream()
                .map(user -> {

                    long totalTasks =
                            taskRepository.countByAssignedTo(
                                    user.getEmail());

                    long completedTasks =
                            taskRepository.countByAssignedToAndStatus(
                                    user.getEmail(),
                                    "COMPLETED");

                    return new MemberWorkloadResponse(
                            user.getId(),
                            user.getName(),
                            user.getEmail(),
                            totalTasks,
                            completedTasks
                    );
                })
                .collect(Collectors.toList());
    }
}