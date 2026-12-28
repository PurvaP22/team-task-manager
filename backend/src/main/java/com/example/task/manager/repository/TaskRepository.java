package com.example.task.manager.repository;

import com.example.task.manager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TaskRepository
        extends JpaRepository<Task, Long> {

    List<Task> findByAssignedTo(String assignedTo);

    List<Task> findByStatus(String status);

    List<Task> findByPriority(String priority);

    List<Task> findByAssignedToAndStatus(
            String assignedTo,
            String status
    );

    List<Task> findByDueDateBefore(LocalDate date);

    long countByAssignedTo(String assignedTo);

    long countByStatus(String status);

    long countByPriority(String priority);

long countByAssignedToAndStatus(
        String assignedTo,
        String status
);

  
}